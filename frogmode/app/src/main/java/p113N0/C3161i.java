package p113N0;

import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p146R0.C3721A;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;

/* renamed from: N0.i */
/* loaded from: classes3.dex */
public final class C3161i {

    /* renamed from: a */
    public int f11330a;

    /* renamed from: b */
    public float f11331b;

    /* renamed from: c */
    public final Object f11332c;

    public C3161i(int i8, C3157e c3157e) {
        this.f11330a = i8;
        this.f11332c = c3157e;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float m5536a(int i8, boolean z8, boolean z9, boolean z10) {
        boolean z11;
        int i9;
        int i10 = 1;
        C3721A c3721a = (C3721A) this.f11332c;
        if (z8) {
            int m7178t = AbstractC4002a.m7178t(c3721a.f13506e, i8, z8);
            int lineStart = c3721a.f13506e.getLineStart(m7178t);
            int m6886f = c3721a.m6886f(m7178t);
            if (i8 == lineStart || i8 == m6886f) {
                z11 = true;
                int i11 = i8 * 4;
                if (z10) {
                    i10 = z11 ? 2 : 3;
                } else if (z11) {
                    i10 = 0;
                }
                i9 = i11 + i10;
                if (this.f11330a != i9) {
                    return this.f11331b;
                }
                float m6888h = z10 ? c3721a.m6888h(i8, z8) : c3721a.m6889i(i8, z8);
                if (z9) {
                    this.f11330a = i9;
                    this.f11331b = m6888h;
                }
                return m6888h;
            }
        }
        z11 = false;
        int i112 = i8 * 4;
        if (z10) {
        }
        i9 = i112 + i10;
        if (this.f11330a != i9) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m5537b(float f8, AbstractC3097c abstractC3097c) {
        C3160h c3160h;
        int i8;
        C3161i c3161i;
        if (abstractC3097c instanceof C3160h) {
            c3160h = (C3160h) abstractC3097c;
            int i9 = c3160h.f11329s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3160h.f11329s = i9 - Integer.MIN_VALUE;
                Object obj = c3160h.f11327q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3160h.f11329s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Float f9 = new Float(f8);
                    c3160h.f11326p = this;
                    c3160h.f11329s = 1;
                    obj = ((C3157e) this.f11332c).mo3i(f9, c3160h);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    c3161i = this;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c3161i = c3160h.f11326p;
                    AbstractC4759u.m7881Y(obj);
                }
                c3161i.f11331b += ((Number) obj).floatValue();
                return C0900B.f3255a;
            }
        }
        c3160h = new C3160h(this, abstractC3097c);
        Object obj2 = c3160h.f11327q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3160h.f11329s;
        if (i8 != 0) {
        }
        c3161i.f11331b += ((Number) obj2).floatValue();
        return C0900B.f3255a;
    }

    public C3161i(C3721A c3721a) {
        this.f11332c = c3721a;
        this.f11330a = -1;
    }
}
