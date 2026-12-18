# Networking Day 2 (Tuesday topics)

## TCP vs UDP
- TCP: connection-oriented, reliable, ordered, retransmission, flow and congestion control. Header at least 20 bytes. Used for web, email, file transfer, SSH.
- UDP: connectionless, no delivery or order guarantee, low overhead, 8-byte header. Used for live video/voice, gaming, DNS queries.
- HTTP/3 uses QUIC over UDP.

## TCP three-way handshake
1. SYN (client asks to connect)
2. SYN-ACK (server agrees and sends its own SYN)
3. ACK (client confirms, connection established)

## Ports
- Port = identifies the application on a device (IP identifies the device). Range 0 to 65535.
- Well-known 0-1023, registered 1024-49151, dynamic 49152-65535.
- 22 SSH, 53 DNS, 80 HTTP, 443 HTTPS, 25 SMTP, 3306 MySQL, 5432 PostgreSQL, 3389 RDP.

## DNS
- Translates domain names to IP addresses.
- Resolution: browser cache, OS cache, resolver, root server, TLD server (.com), authoritative server, answer cached.
- Records: A (IPv4), AAAA (IPv6), MX (mail), CNAME (alias), NS (name server).

## Commands
- ping: connectivity and round-trip time. Failed ping does not always mean down (ICMP may be blocked).
- traceroute (tracert on Windows): path of hops using increasing TTL.
- nslookup and dig: DNS lookups. dig shows QUESTION, ANSWER, TTL, SERVER, status.

## My lab observation
- `traceroute google.com` showed 29 of 30 hops as `* * *`. Cause: routers or firewalls not replying to probes (ICMP/UDP filtered). Not proof they are offline.

## Pending
- CIDR checkpoint, Wireshark write-up (3 protocols).