package org.apache.cordova.android;

import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes7.dex */
public class DHCP extends CordovaPlugin {
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) {
        JSONObject r = new JSONObject();
        try {
            if (action.equals("getDHCP")) {
                JSONObject ip = getRouterIPAddress();
                callbackContext.success(ip);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            callbackContext.success(r);
            return true;
        }
    }

    private String formatIP(int ip) {
        return String.format("%d.%d.%d.%d", new Object[]{Integer.valueOf(ip & 255), Integer.valueOf((ip >> 8) & 255), Integer.valueOf((ip >> 16) & 255), Integer.valueOf((ip >> 24) & 255)});
    }

    private String getHotspotIPAddress() {
        String fallbackIP = null;
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            System.out.println("DHCP Plugin: Scanning " + list.size() + " network interfaces");
            for (NetworkInterface intf : list) {
                String interfaceName = intf.getName().toLowerCase();
                System.out.println("DHCP Plugin: Checking interface: " + interfaceName);
                if (!interfaceName.equals("lo") && !interfaceName.equals("lo0")) {
                    for (InetAddress addr : Collections.list(intf.getInetAddresses())) {
                        if (!addr.isLoopbackAddress() && (addr instanceof Inet4Address)) {
                            String ip = addr.getHostAddress();
                            System.out.println("DHCP Plugin: Found IPv4 address: " + ip + " on interface: " + interfaceName);
                            if (ip.startsWith("192.168.") || ip.startsWith("10.") || ip.startsWith("172.16.") || ip.startsWith("172.17.") || ip.startsWith("172.18.") || ip.startsWith("172.19.") || ip.startsWith("172.20.") || ip.startsWith("172.21.") || ip.startsWith("172.22.") || ip.startsWith("172.23.") || ip.startsWith("172.24.") || ip.startsWith("172.25.") || ip.startsWith("172.26.") || ip.startsWith("172.27.") || ip.startsWith("172.28.") || ip.startsWith("172.29.") || ip.startsWith("172.30.") || ip.startsWith("172.31.")) {
                                if (!interfaceName.contains("wlan") && !interfaceName.contains("ap") && !interfaceName.contains("hotspot") && !interfaceName.contains("tether") && !interfaceName.contains("p2p") && !interfaceName.contains("softap")) {
                                    if (fallbackIP == null) {
                                        fallbackIP = ip;
                                        System.out.println("DHCP Plugin: Storing fallback IP: " + ip + " from interface: " + interfaceName);
                                    }
                                }
                                System.out.println("DHCP Plugin: Hotspot IP detected on hotspot interface: " + ip);
                                return ip;
                            }
                        }
                    }
                }
            }
            if (fallbackIP != null) {
                System.out.println("DHCP Plugin: Using fallback private IP: " + fallbackIP);
                return fallbackIP;
            }
            System.out.println("DHCP Plugin: No private IP found");
            return null;
        } catch (Exception e) {
            System.out.println("DHCP Plugin: Error scanning interfaces: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    private JSONObject getRouterIPAddress() {
        WifiManager wifiManager = (WifiManager) this.cordova.getActivity().getSystemService("wifi");
        DhcpInfo dhcp = wifiManager.getDhcpInfo();
        JSONObject dhcpData = new JSONObject();
        try {
            System.out.println("DHCP Plugin: WiFi DHCP Info - Gateway: " + formatIP(dhcp.gateway) + ", IP: " + formatIP(dhcp.ipAddress) + ", Netmask: " + formatIP(dhcp.netmask));
            String hotspotIP = getHotspotIPAddress();
            System.out.println("DHCP Plugin: Hotspot IP result: " + hotspotIP);
            if (hotspotIP != null && !hotspotIP.equals("0.0.0.0")) {
                System.out.println("DHCP Plugin: Using hotspot mode with IP: " + hotspotIP);
                dhcpData.put("gateway", hotspotIP);
                dhcpData.put("ipaddr", hotspotIP);
                dhcpData.put("netmask", "255.255.255.0");
                dhcpData.put("dns1", hotspotIP);
                dhcpData.put("dns2", "8.8.8.8");
            } else {
                System.out.println("DHCP Plugin: Using regular WiFi mode");
                dhcpData.put("gateway", formatIP(dhcp.gateway));
                dhcpData.put("ipaddr", formatIP(dhcp.ipAddress));
                dhcpData.put("netmask", formatIP(dhcp.netmask));
                dhcpData.put("dns1", formatIP(dhcp.dns1));
                dhcpData.put("dns2", formatIP(dhcp.dns2));
            }
            dhcpData.put("Ipv6", ipv6Address(false));
        } catch (Exception e) {
            System.out.println("DHCP Plugin: Error in getRouterIPAddress: " + e.getMessage());
            e.printStackTrace();
        }
        return dhcpData;
    }

    private JSONArray ipv6Address(Boolean useIPv4) {
        ArrayList arrayList;
        String val = "";
        JSONObject r = new JSONObject();
        JSONArray recordArray = new JSONArray();
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            System.out.println("DHCP Plugin: IPv6 scanning " + list.size() + " interfaces");
            for (NetworkInterface intf : list) {
                String interfaceName = intf.getName();
                ArrayList<InetAddress> list2 = Collections.list(intf.getInetAddresses());
                System.out.println("DHCP Plugin: Interface " + interfaceName + " has " + list2.size() + " addresses");
                for (InetAddress addr : list2) {
                    if (addr.isLoopbackAddress()) {
                        arrayList = list;
                    } else {
                        JSONObject obj = new JSONObject();
                        String sAddr = addr.getHostAddress();
                        boolean isIPv4 = sAddr.indexOf(58) < 0;
                        System.out.println("DHCP Plugin: Found address: " + sAddr + " (IPv4: " + isIPv4 + ") on interface: " + interfaceName);
                        if (isIPv4) {
                            obj.put("addr", sAddr);
                            obj.put("networkName", addr.getHostName());
                            recordArray.put(obj);
                            val = val + ';' + sAddr;
                        }
                        if (isIPv4) {
                            arrayList = list;
                        } else {
                            int delim = sAddr.indexOf(37);
                            arrayList = list;
                            val = val + ';' + (delim < 0 ? sAddr.toUpperCase() : sAddr.substring(0, delim).toUpperCase());
                            obj.put("addr", delim < 0 ? sAddr.toUpperCase() : sAddr.substring(0, delim).toUpperCase());
                            recordArray.put(obj);
                        }
                    }
                    list = arrayList;
                }
            }
            r.put("result", recordArray);
            System.out.println("DHCP Plugin: IPv6 collection complete, found " + recordArray.length() + " addresses");
        } catch (Exception ex) {
            System.out.println("DHCP Plugin: Error in ipv6Address: " + ex.getMessage());
            ex.printStackTrace();
        }
        return recordArray;
    }
}
