package p391s6;

import java.util.HashMap;

/* renamed from: s6.a */
/* loaded from: classes3.dex */
public final class C10890a {

    /* renamed from: c */
    public static final HashMap f46295c;

    /* renamed from: d */
    public static final HashMap f46296d;

    /* renamed from: a */
    public final int f46297a;

    /* renamed from: b */
    public final int[] f46298b;

    static {
        int[] iArr = {48, 57};
        int[] iArr2 = {9, 10, 12, 13, 32, 32};
        int[] iArr3 = {48, 57, 65, 90, 95, 95, 97, 122};
        HashMap hashMap = new HashMap();
        f46295c = hashMap;
        hashMap.put("\\d", new C10890a(iArr, 1));
        hashMap.put("\\D", new C10890a(iArr, -1));
        hashMap.put("\\s", new C10890a(iArr2, 1));
        hashMap.put("\\S", new C10890a(iArr2, -1));
        hashMap.put("\\w", new C10890a(iArr3, 1));
        hashMap.put("\\W", new C10890a(iArr3, -1));
        int[] iArr4 = {48, 57, 65, 90, 97, 122};
        int[] iArr5 = {65, 90, 97, 122};
        int[] iArr6 = {0, 127};
        int[] iArr7 = {9, 9, 32, 32};
        int[] iArr8 = {0, 31, 127, 127};
        int[] iArr9 = {48, 57};
        int[] iArr10 = {33, 126};
        int[] iArr11 = {97, 122};
        int[] iArr12 = {32, 126};
        int[] iArr13 = {33, 47, 58, 64, 91, 96, 123, 126};
        int[] iArr14 = {9, 13, 32, 32};
        int[] iArr15 = {65, 90};
        int[] iArr16 = {48, 57, 65, 90, 95, 95, 97, 122};
        int[] iArr17 = {48, 57, 65, 70, 97, 102};
        HashMap hashMap2 = new HashMap();
        f46296d = hashMap2;
        hashMap2.put("[:alnum:]", new C10890a(iArr4, 1));
        hashMap2.put("[:^alnum:]", new C10890a(iArr4, -1));
        hashMap2.put("[:alpha:]", new C10890a(iArr5, 1));
        hashMap2.put("[:^alpha:]", new C10890a(iArr5, -1));
        hashMap2.put("[:ascii:]", new C10890a(iArr6, 1));
        hashMap2.put("[:^ascii:]", new C10890a(iArr6, -1));
        hashMap2.put("[:blank:]", new C10890a(iArr7, 1));
        hashMap2.put("[:^blank:]", new C10890a(iArr7, -1));
        hashMap2.put("[:cntrl:]", new C10890a(iArr8, 1));
        hashMap2.put("[:^cntrl:]", new C10890a(iArr8, -1));
        hashMap2.put("[:digit:]", new C10890a(iArr9, 1));
        hashMap2.put("[:^digit:]", new C10890a(iArr9, -1));
        hashMap2.put("[:graph:]", new C10890a(iArr10, 1));
        hashMap2.put("[:^graph:]", new C10890a(iArr10, -1));
        hashMap2.put("[:lower:]", new C10890a(iArr11, 1));
        hashMap2.put("[:^lower:]", new C10890a(iArr11, -1));
        hashMap2.put("[:print:]", new C10890a(iArr12, 1));
        hashMap2.put("[:^print:]", new C10890a(iArr12, -1));
        hashMap2.put("[:punct:]", new C10890a(iArr13, 1));
        hashMap2.put("[:^punct:]", new C10890a(iArr13, -1));
        hashMap2.put("[:space:]", new C10890a(iArr14, 1));
        hashMap2.put("[:^space:]", new C10890a(iArr14, -1));
        hashMap2.put("[:upper:]", new C10890a(iArr15, 1));
        hashMap2.put("[:^upper:]", new C10890a(iArr15, -1));
        hashMap2.put("[:word:]", new C10890a(iArr16, 1));
        hashMap2.put("[:^word:]", new C10890a(iArr16, -1));
        hashMap2.put("[:xdigit:]", new C10890a(iArr17, 1));
        hashMap2.put("[:^xdigit:]", new C10890a(iArr17, -1));
    }

    public C10890a(int[] iArr, int i8) {
        this.f46297a = i8;
        this.f46298b = iArr;
    }
}
