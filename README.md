| TC ID | Technique | x | y | Path (node) | ลำดับ if (T = x>y) |
|---|---|---|---|---|---|
| TC1 | Loop testing (0 รอบ) | 5 | 0 | 1-2-7 | – |
| TC2 | Loop testing (0 รอบ) / EP | 5 | -1 | 1-2-7 | – |
| TC3 | Loop 1 รอบ / BVA | 1 | 1 | 1-2-3-5-6-2-7 | F |
| TC4 | Loop 1 รอบ / BVA | 2 | 1 | 1-2-3-4-6-2-7 | T |
| TC5 | Loop 2 รอบ | 5 | 2 | 1-2-3-4-6-2-3-4-6-2-7 | TT |