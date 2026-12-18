# Networking

Notes, labs and practice for the networking track of my 15-week roadmap (Dec 14, 2026 to Mar 27, 2027).

## Progress
| Day | Topics | Status |
|-----|--------|--------|
| Day 1 (Dec 14) | OSI, TCP/IP, encapsulation, IP addressing, subnet masks | Done |
| Day 2 (Dec 16) | TCP vs UDP, three-way handshake, ports, DNS, ping, traceroute, nslookup, dig | Done |
| CIDR | Notation and checkpoint | Pending |
| Wireshark | Capture ping, DNS and HTTP, with a write-up | Pending |

## Notes
- `day1_notes.md`: OSI, TCP/IP, encapsulation, IP addressing, subnetting
- `day2_notes.md`: TCP vs UDP, handshake, ports, DNS, commands

## Key points to remember
- Data units: Data, Segment, Packet, Frame, Bits
- Usable hosts = 2^(host bits) minus 2, where host bits = 32 minus prefix
- TCP handshake: SYN, SYN-ACK, ACK
- Ports: 22 SSH, 53 DNS, 80 HTTP, 443 HTTPS, 5432 PostgreSQL
- DNS records: A (IPv4), AAAA (IPv6), MX (mail), CNAME (alias), NS (name server)

## Labs
- Ran ping, traceroute, nslookup and dig on my Ubuntu VM.
- `traceroute google.com` showed `* * *` on most hops. Routers or firewalls do not reply to the probes, which does not mean they are offline.

## Mistakes and learning
- Mixed up network, broadcast and host addresses in subnetting. Fix: find the block size first, then write out the ranges.

## Pending
- CIDR checkpoint
- Wireshark write-up
