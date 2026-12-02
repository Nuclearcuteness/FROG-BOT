package p144Q7;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import p136P7.C3565A;
import p195W6.AbstractC5444k;

/* renamed from: Q7.f */
/* loaded from: classes3.dex */
public final class C3710f {

    /* renamed from: a */
    public final C3565A f13445a;

    /* renamed from: b */
    public final boolean f13446b;

    /* renamed from: c */
    public final String f13447c;

    /* renamed from: d */
    public final long f13448d;

    /* renamed from: e */
    public final long f13449e;

    /* renamed from: f */
    public final long f13450f;

    /* renamed from: g */
    public final int f13451g;

    /* renamed from: h */
    public final long f13452h;

    /* renamed from: i */
    public final int f13453i;

    /* renamed from: j */
    public final int f13454j;

    /* renamed from: k */
    public final Long f13455k;

    /* renamed from: l */
    public final Long f13456l;

    /* renamed from: m */
    public final Long f13457m;

    /* renamed from: n */
    public final Integer f13458n;

    /* renamed from: o */
    public final Integer f13459o;

    /* renamed from: p */
    public final Integer f13460p;

    /* renamed from: q */
    public final ArrayList f13461q;

    public C3710f(C3565A c3565a, boolean z8, String str, long j8, long j9, long j10, int i8, long j11, int i9, int i10, Long l8, Long l9, Long l10, Integer num, Integer num2, Integer num3) {
        AbstractC5444k.m9028h(c3565a, "canonicalPath");
        AbstractC5444k.m9028h(str, "comment");
        this.f13445a = c3565a;
        this.f13446b = z8;
        this.f13447c = str;
        this.f13448d = j8;
        this.f13449e = j9;
        this.f13450f = j10;
        this.f13451g = i8;
        this.f13452h = j11;
        this.f13453i = i9;
        this.f13454j = i10;
        this.f13455k = l8;
        this.f13456l = l9;
        this.f13457m = l10;
        this.f13458n = num;
        this.f13459o = num2;
        this.f13460p = num3;
        this.f13461q = new ArrayList();
    }

    public /* synthetic */ C3710f(C3565A c3565a, boolean z8, String str, long j8, long j9, long j10, int i8, long j11, int i9, int i10, Long l8, Long l9, Long l10, int i11) {
        this(c3565a, z8, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? -1L : j8, (i11 & 16) != 0 ? -1L : j9, (i11 & 32) != 0 ? -1L : j10, (i11 & 64) != 0 ? -1 : i8, (i11 & 128) != 0 ? -1L : j11, (i11 & 256) != 0 ? -1 : i9, (i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? -1 : i10, (i11 & 1024) != 0 ? null : l8, (i11 & 2048) != 0 ? null : l9, (i11 & 4096) != 0 ? null : l10, null, null, null);
    }
}
