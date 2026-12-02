package p414v7;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p070I0.C1639s;
import p195W6.AbstractC5444k;

/* renamed from: v7.t */
/* loaded from: classes.dex */
public final class C11619t {

    /* renamed from: e */
    public static final long[] f49272e = new long[0];

    /* renamed from: a */
    public final SerialDescriptor f49273a;

    /* renamed from: b */
    public final C1639s f49274b;

    /* renamed from: c */
    public long f49275c;

    /* renamed from: d */
    public final long[] f49276d;

    public C11619t(SerialDescriptor serialDescriptor, C1639s c1639s) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        this.f49273a = serialDescriptor;
        this.f49274b = c1639s;
        int mo15778e = serialDescriptor.mo15778e();
        if (mo15778e <= 64) {
            this.f49275c = mo15778e != 64 ? (-1) << mo15778e : 0L;
            this.f49276d = f49272e;
            return;
        }
        this.f49275c = 0L;
        int i8 = (mo15778e - 1) >>> 6;
        long[] jArr = new long[i8];
        if ((mo15778e & 63) != 0) {
            jArr[i8 - 1] = (-1) << mo15778e;
        }
        this.f49276d = jArr;
    }
}
