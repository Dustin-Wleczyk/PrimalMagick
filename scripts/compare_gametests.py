#!/usr/bin/env python3
"""Compare Minecraft GameTest runs by namespaced test ID."""
import argparse
import csv
import re
import sys
from pathlib import Path
from xml.etree import ElementTree


def read_run(path: Path, log_path: Path) -> dict[str, tuple[str, str]]:
    results = {}
    for case in ElementTree.parse(path).iter('testcase'):
        test_id = case.attrib['name']
        if test_id in results:
            raise ValueError(f'{path}: duplicate test {test_id}; use a single complete run')
        result = next((child for child in case if child.tag in {'failure', 'error', 'skipped'}), None)
        results[test_id] = ('passed', '') if result is None else (result.tag, result.get('message', ''))
    # The original NeoForge reporter omits the final failures of retryable tests from XML.
    log_lines = log_path.read_text().splitlines()
    summaries = [(index, match) for index, line in enumerate(log_lines)
                 if (match := re.search(r'(\d+) GAME TESTS COMPLETE', line))]
    if len(summaries) != 1:
        raise ValueError(f'{log_path}: expected one complete GameTest summary')
    summary_line, summary = summaries[0]
    failures = list(re.finditer(r'\[minecraft/GameTestServer\]:\s+- ([\w.\-]+:[\w./\-]+): (.*)',
                                '\n'.join(log_lines[summary_line:])))
    for match in failures:
        test_id, detail = match.groups()
        state, _ = results.get(test_id, ('failure', ''))
        if state == 'passed':
            raise ValueError(f'{test_id}: XML and console results disagree')
        results[test_id] = (state, detail)
    if len(results) != int(summary[1]):
        raise ValueError(f'{path}: found {len(results)} results, console reported {summary[1]}')
    return results


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('baseline', type=Path)
    parser.add_argument('baseline_log', type=Path)
    parser.add_argument('target', type=Path)
    parser.add_argument('target_log', type=Path)
    args = parser.parse_args()
    baseline = read_run(args.baseline, args.baseline_log)
    target = read_run(args.target, args.target_log)
    if len(baseline) != 162:
        parser.error(f'expected 162 baseline tests, found {len(baseline)}')

    rows = csv.writer(sys.stdout, dialect='excel-tab', lineterminator='\n')
    rows.writerow(('test_id', 'baseline', 'target', 'baseline_detail', 'target_detail'))
    regression = False
    for test_id in sorted(baseline.keys() | target.keys()):
        before, before_detail = baseline.get(test_id, ('missing', ''))
        after, after_detail = target.get(test_id, ('missing', ''))
        rows.writerow((test_id, before, after, before_detail, after_detail))
        regression |= after == 'missing' or (after != 'passed' and before in {'missing', 'passed'})
    return int(regression)


if __name__ == '__main__':
    sys.exit(main())
