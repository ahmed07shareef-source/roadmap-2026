# Networking Notes

## Day 1 (Dec 14)

### OSI model (Open Systems Interconnection)
| Layer | Name         | Job                                  | Examples                  |
|-------|--------------|--------------------------------------|---------------------------|
| 7     | Application  | network services for apps            | HTTP, DNS, SMTP           |
| 6     | Presentation | data format, encryption, compression | TLS concepts, JPEG, UTF-8 |
| 5     | Session      | start, manage, end sessions          | session management        |
| 4     | Transport    | end-to-end delivery, ports           | TCP, UDP                  |
| 3     | Network      | logical addressing, routing          | IP, routers               |
| 2     | Data Link    | framing, local delivery, MAC         | Ethernet, switches        |
| 1     | Physical     | raw bits over a medium               | cables, radio signals     |

- Data units: Data, Segment (TCP) or Datagram (UDP), Packet, Frame, Bits.

### TCP/IP model (4 layers)
- Application (OSI 7, 6, 5), Transport (OSI 4), Internet (OSI 3), Network Access (OSI 2, 1).
- OSI is a 7-layer reference model (ISO). TCP/IP is the practical protocol suite used on the Internet (DARPA/DoD).

### Encapsulation and decapsulation
- **Encapsulation (sender):** each layer adds headers (and a trailer at Data Link) as data moves down.
- Order: Data, Segment, Packet, Frame, Bits.
- Transport adds ports. Network adds IP addresses. Data Link adds MAC addresses and the trailer (Frame Check Sequence, for error detection).
- **Decapsulation (receiver):** the reverse, each layer removes its own header.
- MAC addresses work on the local link. IP addresses work across networks. Routers replace the frame at each hop.

### IP addressing
- **IPv4:** 32 bits, 4 octets (0 to 255), decimal.
- **IPv6:** 128 bits, hexadecimal groups, larger address space.
- **Public IP:** used on the Internet, globally unique, assigned by an ISP.
- **Private IP:** used inside private networks, not routable on the Internet, uses NAT to reach it.
- **Private ranges (RFC 1918):** 10.0.0.0/8, 172.16.0.0/12, 192.168.0.0/16.
- **Static** (fixed) vs **dynamic** (assigned automatically by DHCP).
- DHCP (Dynamic Host Configuration Protocol) gives an IP address, subnet mask, default gateway and DNS server.

### Subnet masks
- A 32-bit value that splits an IP address into a network part and a host part.
- 1 bits are network, 0 bits are host.
- Host bits = 32 minus prefix length.
- Usable hosts = 2^(host bits) minus 2 (one network address, one broadcast address).
- Common masks: /8 = 255.0.0.0, /16 = 255.255.0.0, /24 = 255.255.255.0, /25 = .128, /26 = .192, /27 = .224, /28 = .240.

### Worked examples
- **192.168.1.70/26:** block size 64, subnet 192.168.1.64 to .127. Network .64, broadcast .127, usable hosts .65 to .126.
- **192.168.1.130/26:** network .128, broadcast .191, first host .129, last host .190.

### Method for any /26 to /30 problem
1. Block size = 256 minus the mask's last octet value.
2. Find which multiple of the block size the address falls in. That is the network address.
3. Broadcast = next network address minus 1.
4. First host = network + 1. Last host = broadcast minus 1.

### Mistake to remember
- Don't mix up network address, broadcast address and host addresses.

### Pending
- CIDR notation and checkpoint (Day 2).