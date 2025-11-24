package com.vpnshop.service;

import org.springframework.stereotype.Service;

@Service
public class OpenVpnService {

    public String generateClientOvpn(String serverAddress, String clientToken) {
        String template = """client
dev tun
proto udp
remote %s 1194
resolv-retry infinite
nobind
persist-key
persist-tun
remote-cert-tls server
verb 3

# auth token (simple)
<auth-user-pass>
%s
</auth-user-pass>

# certificates should be inserted here in production
# <ca>...</ca>
""";
        return String.format(template, serverAddress, clientToken);
    }
}
