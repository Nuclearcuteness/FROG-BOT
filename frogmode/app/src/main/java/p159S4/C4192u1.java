package p159S4;

import java.util.ArrayList;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p244c1.AbstractC6453h;
import p264e5.AbstractC7027x0;
import p264e5.C7006n;
import p273f5.AbstractC7277l1;
import p273f5.C7301t1;
import p295i0.InterfaceC7738q;

/* renamed from: S4.u1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4192u1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15702m;

    /* renamed from: n */
    public final /* synthetic */ int f15703n;

    /* renamed from: o */
    public final /* synthetic */ boolean f15704o;

    /* renamed from: p */
    public final /* synthetic */ Object f15705p;

    /* renamed from: q */
    public final /* synthetic */ Object f15706q;

    /* renamed from: r */
    public final /* synthetic */ Object f15707r;

    public /* synthetic */ C4192u1(C7301t1 c7301t1, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, int i8, int i9) {
        this.f15702m = 3;
        this.f15705p = c7301t1;
        this.f15706q = interfaceC5040a;
        this.f15707r = interfaceC7738q;
        this.f15704o = z8;
        this.f15703n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15702m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f15703n | 1);
                ArrayList arrayList = (ArrayList) this.f15705p;
                EnumC4098O0 enumC4098O0 = (EnumC4098O0) this.f15706q;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f15707r;
                AbstractC4107R1.m7285n(arrayList, this.f15704o, enumC4098O0, interfaceC5042c, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                C7006n c7006n = (C7006n) this.f15705p;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f15706q;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f15707r;
                AbstractC6453h.m11091k(c7006n, this.f15703n, this.f15704o, interfaceC7738q, interfaceC5040a, (C5155q) obj, m8587h02);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(1);
                String str = (String) this.f15705p;
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f15706q;
                AbstractC7027x0.m12305p(this.f15703n, m8587h03, interfaceC5040a2, (C5155q) obj, (InterfaceC7738q) this.f15707r, str, this.f15704o);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f15704o;
                AbstractC7277l1.m12538A((C7301t1) this.f15705p, (InterfaceC5040a) this.f15706q, (InterfaceC7738q) this.f15707r, z8, (C5155q) obj, m8587h04, this.f15703n);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4192u1(Object obj, int i8, boolean z8, Object obj2, Object obj3, int i9, int i10) {
        this.f15702m = i10;
        this.f15705p = obj;
        this.f15703n = i8;
        this.f15704o = z8;
        this.f15706q = obj2;
        this.f15707r = obj3;
    }

    public /* synthetic */ C4192u1(ArrayList arrayList, boolean z8, EnumC4098O0 enumC4098O0, InterfaceC5042c interfaceC5042c, int i8) {
        this.f15702m = 0;
        this.f15705p = arrayList;
        this.f15704o = z8;
        this.f15706q = enumC4098O0;
        this.f15707r = interfaceC5042c;
        this.f15703n = i8;
    }
}
