package p273f5;

import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p300i5.AbstractC8276x5;
import p396t3.C11122w;

/* renamed from: f5.A1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7186A1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f28904m = 0;

    /* renamed from: n */
    public final /* synthetic */ int f28905n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f28906o;

    /* renamed from: p */
    public final /* synthetic */ Object f28907p;

    /* renamed from: q */
    public final /* synthetic */ Object f28908q;

    /* renamed from: r */
    public final /* synthetic */ Object f28909r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f28910s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f28911t;

    public /* synthetic */ C7186A1(int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, C5130d0 c5130d02, C5130d0 c5130d03) {
        this.f28905n = i8;
        this.f28907p = c5130d0;
        this.f28908q = c5130d02;
        this.f28909r = c5130d03;
        this.f28906o = interfaceC5122Z;
        this.f28910s = interfaceC5122Z2;
        this.f28911t = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f28904m) {
            case 0:
                C5130d0 c5130d0 = (C5130d0) this.f28907p;
                int max = Math.max(c5130d0.m8389f(), 60);
                AbstractC6581D.m11783h((C5130d0) this.f28908q, c5130d0, (C5130d0) this.f28909r, this.f28906o, this.f28910s, this.f28911t, this.f28905n, max, 0, 256);
                break;
            default:
                Integer valueOf = Integer.valueOf(this.f28905n);
                AbstractC8276x5.m13845q((StreamItem) this.f28908q, (List) this.f28909r, (C5136g0) this.f28910s, (C5132e0) this.f28911t, this.f28906o, (C11122w) this.f28907p, valueOf);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7186A1(C11122w c11122w, int i8, StreamItem streamItem, List list, C5136g0 c5136g0, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z) {
        this.f28907p = c11122w;
        this.f28905n = i8;
        this.f28908q = streamItem;
        this.f28909r = list;
        this.f28910s = c5136g0;
        this.f28911t = c5132e0;
        this.f28906o = interfaceC5122Z;
    }
}
