package p300i5;

import com.anilili.playback.PlaybackService;
import java.util.List;
import p019C1.C0431a;
import p041E6.C0900B;
import p078J.C1883t;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5089I;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: i5.d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8075d4 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f34125m;

    /* renamed from: n */
    public final /* synthetic */ boolean f34126n;

    /* renamed from: o */
    public final /* synthetic */ boolean f34127o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f34128p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f34129q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f34130r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f34131s;

    public /* synthetic */ C8075d4(boolean z8, boolean z9, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, int i8) {
        this.f34125m = i8;
        this.f34126n = z8;
        this.f34127o = z9;
        this.f34128p = interfaceC5122Z;
        this.f34129q = interfaceC5122Z2;
        this.f34130r = interfaceC5122Z3;
        this.f34131s = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f34125m) {
            case 0:
                boolean z8 = this.f34126n;
                boolean z9 = this.f34127o;
                final InterfaceC5122Z interfaceC5122Z = this.f34128p;
                final InterfaceC5122Z interfaceC5122Z2 = this.f34129q;
                final InterfaceC5122Z interfaceC5122Z3 = this.f34130r;
                final InterfaceC5122Z interfaceC5122Z4 = this.f34131s;
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                C3057n0.f11008a.m5415e("PlayerSurface episode navigator registered hasPrev=" + z8 + " hasNext=" + z9);
                final int i8 = 0;
                InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: i5.c4
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj2) {
                        InterfaceC5040a interfaceC5040a;
                        C0900B c0900b = C0900B.f3255a;
                        InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z4;
                        InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z3;
                        InterfaceC5122Z interfaceC5122Z7 = interfaceC5122Z2;
                        InterfaceC5122Z interfaceC5122Z8 = interfaceC5122Z;
                        int i9 = i8;
                        int intValue = ((Integer) obj2).intValue();
                        switch (i9) {
                            case 0:
                                AbstractC10303E.m16439C("PlayerSurface episode navigator direction=", intValue, C3057n0.f11008a);
                                if (intValue > 0) {
                                    List list = AbstractC8276x5.f35673a;
                                    if (((Boolean) interfaceC5122Z8.getValue()).booleanValue()) {
                                        ((InterfaceC5040a) interfaceC5122Z7.getValue()).mo15a();
                                        break;
                                    }
                                }
                                if (intValue < 0) {
                                    List list2 = AbstractC8276x5.f35673a;
                                    if (((Boolean) interfaceC5122Z6.getValue()).booleanValue() && (interfaceC5040a = (InterfaceC5040a) interfaceC5122Z5.getValue()) != null) {
                                        interfaceC5040a.mo15a();
                                        break;
                                    }
                                }
                                break;
                            default:
                                AbstractC10303E.m16439C("Embed player episode navigator direction=", intValue, C3057n0.f11008a);
                                if (intValue > 0 && ((Boolean) interfaceC5122Z8.getValue()).booleanValue()) {
                                    ((InterfaceC5040a) interfaceC5122Z7.getValue()).mo15a();
                                    break;
                                } else if (intValue < 0 && ((Boolean) interfaceC5122Z6.getValue()).booleanValue()) {
                                    ((InterfaceC5040a) interfaceC5122Z5.getValue()).mo15a();
                                    break;
                                }
                                break;
                        }
                        return c0900b;
                    }
                };
                C0431a c0431a = PlaybackService.f26556M;
                PlaybackService.f26567X = interfaceC5042c;
                return new C1883t(9, interfaceC5042c);
            default:
                boolean z10 = this.f34126n;
                boolean z11 = this.f34127o;
                final InterfaceC5122Z interfaceC5122Z5 = this.f34128p;
                final InterfaceC5122Z interfaceC5122Z6 = this.f34129q;
                final InterfaceC5122Z interfaceC5122Z7 = this.f34130r;
                final InterfaceC5122Z interfaceC5122Z8 = this.f34131s;
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                final int i9 = 1;
                InterfaceC5042c interfaceC5042c2 = new InterfaceC5042c() { // from class: i5.c4
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj2) {
                        InterfaceC5040a interfaceC5040a;
                        C0900B c0900b = C0900B.f3255a;
                        InterfaceC5122Z interfaceC5122Z52 = interfaceC5122Z8;
                        InterfaceC5122Z interfaceC5122Z62 = interfaceC5122Z7;
                        InterfaceC5122Z interfaceC5122Z72 = interfaceC5122Z6;
                        InterfaceC5122Z interfaceC5122Z82 = interfaceC5122Z5;
                        int i92 = i9;
                        int intValue = ((Integer) obj2).intValue();
                        switch (i92) {
                            case 0:
                                AbstractC10303E.m16439C("PlayerSurface episode navigator direction=", intValue, C3057n0.f11008a);
                                if (intValue > 0) {
                                    List list = AbstractC8276x5.f35673a;
                                    if (((Boolean) interfaceC5122Z82.getValue()).booleanValue()) {
                                        ((InterfaceC5040a) interfaceC5122Z72.getValue()).mo15a();
                                        break;
                                    }
                                }
                                if (intValue < 0) {
                                    List list2 = AbstractC8276x5.f35673a;
                                    if (((Boolean) interfaceC5122Z62.getValue()).booleanValue() && (interfaceC5040a = (InterfaceC5040a) interfaceC5122Z52.getValue()) != null) {
                                        interfaceC5040a.mo15a();
                                        break;
                                    }
                                }
                                break;
                            default:
                                AbstractC10303E.m16439C("Embed player episode navigator direction=", intValue, C3057n0.f11008a);
                                if (intValue > 0 && ((Boolean) interfaceC5122Z82.getValue()).booleanValue()) {
                                    ((InterfaceC5040a) interfaceC5122Z72.getValue()).mo15a();
                                    break;
                                } else if (intValue < 0 && ((Boolean) interfaceC5122Z62.getValue()).booleanValue()) {
                                    ((InterfaceC5040a) interfaceC5122Z52.getValue()).mo15a();
                                    break;
                                }
                                break;
                        }
                        return c0900b;
                    }
                };
                C0431a c0431a2 = PlaybackService.f26556M;
                PlaybackService.f26567X = interfaceC5042c2;
                C3057n0.f11008a.m5415e("Embed player episode navigator registered hasPrev=" + z10 + " hasNext=" + z11);
                return new C1883t(12, interfaceC5042c2);
        }
    }
}
