package p141Q4;

import java.util.ArrayList;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p320k5.C9180U6;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p377r0.InterfaceC10742d;

/* renamed from: Q4.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3697u implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13415m;

    /* renamed from: n */
    public final /* synthetic */ int f13416n;

    /* renamed from: o */
    public final /* synthetic */ int f13417o;

    /* renamed from: p */
    public final /* synthetic */ Object f13418p;

    public /* synthetic */ C3697u(int i8, int i9, C9180U6 c9180u6) {
        this.f13415m = 2;
        this.f13416n = i8;
        this.f13417o = i9;
        this.f13418p = c9180u6;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f13415m) {
            case 0:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                AbstractC1006T.m2108d(this.f13416n, this.f13417o, abstractC1006T, (AbstractC1007U) this.f13418p);
                break;
            case 1:
                AbstractC1006T abstractC1006T2 = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T2, "$this$layout");
                ArrayList arrayList = (ArrayList) this.f13418p;
                int size = arrayList.size();
                int i8 = 0;
                int i9 = 0;
                while (i9 < size) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    AbstractC1007U abstractC1007U = (AbstractC1007U) obj2;
                    AbstractC1006T.m2108d(i8, (this.f13416n - abstractC1007U.f3639n) / 2, abstractC1006T2, abstractC1007U);
                    i8 += abstractC1007U.f3638m + this.f13417o;
                }
                break;
            default:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                int i10 = this.f13416n;
                float m16555e = i10 > 1 ? (C10336f.m16555e(interfaceC10742d.mo2902c()) - C10336f.m16552b(interfaceC10742d.mo2902c())) / (i10 - 1) : 0.0f;
                int i11 = 0;
                while (i11 < i10) {
                    int i12 = this.f13417o;
                    C9180U6 c9180u6 = (C9180U6) this.f13418p;
                    AbstractC10303E.m16458l(interfaceC10742d, i11 == i12 ? c9180u6.f38620a : c9180u6.f38629j, AbstractC10102f.m16042I(i11 * m16555e, 0.0f), AbstractC10102f.m16043J(C10336f.m16552b(interfaceC10742d.mo2902c()), C10336f.m16552b(interfaceC10742d.mo2902c())), 0.0f, null, 0, 120);
                    i11++;
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3697u(Object obj, int i8, int i9, int i10) {
        this.f13415m = i10;
        this.f13418p = obj;
        this.f13416n = i8;
        this.f13417o = i9;
    }
}
