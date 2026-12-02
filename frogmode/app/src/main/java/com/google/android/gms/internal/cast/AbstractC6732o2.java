package com.google.android.gms.internal.cast;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.cast.o2 */
/* loaded from: classes3.dex */
public abstract class AbstractC6732o2 {

    /* renamed from: a */
    public static final Charset f27140a;

    /* renamed from: b */
    public static final byte[] f27141b;

    static {
        Charset.forName("US-ASCII");
        f27140a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f27141b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
