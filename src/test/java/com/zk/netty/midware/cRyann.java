package com.zk.netty.midware;

/**
 * @author cRyann
 * @date 2018/12/11 0011 15:17
 * @description:
 */
public class cRyann {
    final static char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();
    public static void main(String[] args) {
        byte[] bytes = {60, 49, 48, 49, 44, 65, 44, 110, 111, 49, 48, 48, 49, 44, 48, 49, 56, 48, 49, 48, 44, 50, 48, 49, 56, 49, 50, 49, 49, 48, 56, 52, 57, 53, 57, 52, 49, 48, 44, 52, 51, 49, 48, 48, 52, 56, 53, 44, 49, 52, 51, 53, 44, 49, 48, 50, 56, 44, 50, 46, 48, 44, 51, 44, 49, 46, 48, 44, 91, 0, 0, -6, 0, 1, 0, -6, 0, -112, 1, 0, 0, -112, 1, 88, 2, 5, 0, 93, 62};
        System.out.println(new String(bytes));
        String ss = "aa";
        System.out.println(bytes2string(ss.getBytes()));
        System.out.println();
    }



    public static String bytes2string(byte[] src) {
        char[] hexChars = new char[src.length * 2];
        for (int j = 0; j < src.length; j++) {
            int v = src[j] & 0xFF;
            hexChars[j * 2] = HEX_ARRAY[v >>> 4];
            hexChars[j * 2 + 1] = HEX_ARRAY[v & 0x0F];
        }
        return new String(hexChars);
    }

    public static byte[] string2bytes(String hexString) {
        if (hexString == null || hexString.equals("")) {
            return null;
        }
        hexString = hexString.toUpperCase();
        int length = hexString.length() / 2;
        char[] hexChars = hexString.toCharArray();
        byte[] d = new byte[length];
        for (int i = 0; i < length; i++) {
            int pos = i * 2;
            d[i] = (byte) ((byte) "0123456789ABCDEF".indexOf(hexChars[pos]) << 4 | (byte) "0123456789ABCDEF".indexOf(hexChars[pos + 1]));
        }
        return d;
    }
}
