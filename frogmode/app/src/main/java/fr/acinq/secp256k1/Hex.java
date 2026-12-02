package fr.acinq.secp256k1;

import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;

/* loaded from: classes3.dex */
public final class Hex {
    public static final Hex INSTANCE = new Hex();
    private static final Character[] hexCode = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private Hex() {
    }

    public static final byte[] decode(String str) {
        AbstractC5444k.m9028h(str, "hex");
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < str.length(); i8++) {
            char charAt = str.charAt(i8);
            if (!AbstractC3487a.m6315U(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        int i9 = ((sb2.length() >= 2 && sb2.charAt(0) == '0' && sb2.charAt(1) == 'x') || (sb2.length() >= 2 && sb2.charAt(0) == '0' && sb2.charAt(1) == 'X')) ? 2 : 0;
        int length = sb2.length() - i9;
        if (length % 2 != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i10 = length / 2;
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = (i11 * 2) + i9;
            bArr[i11] = (byte) ((decode$hexToBin(sb2.charAt(i12)) * 16) + decode$hexToBin(sb2.charAt(i12 + 1)));
        }
        return bArr;
    }

    private static final int decode$hexToBin(char c6) {
        if ('0' <= c6 && c6 < ':') {
            return c6 - '0';
        }
        if ('a' <= c6 && c6 < 'g') {
            return c6 - 'W';
        }
        if ('A' <= c6 && c6 < 'G') {
            return c6 - '7';
        }
        throw new IllegalArgumentException("illegal hex character: " + c6);
    }

    public static final String encode(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "input");
        StringBuilder sb = new StringBuilder(i9 * 2);
        for (int i10 = 0; i10 < i9; i10++) {
            byte b8 = bArr[i8 + i10];
            Character[] chArr = hexCode;
            sb.append(chArr[(b8 >> 4) & 15].charValue());
            sb.append(chArr[b8 & 15].charValue());
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }

    public static final String encode(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "input");
        return encode(bArr, 0, bArr.length);
    }
}
