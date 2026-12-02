package p320k5;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import p041E6.C0900B;
import p047F3.C1065d;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1120B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p166T3.EnumC4493I;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p186V6.InterfaceC5044e;
import p193W4.C5274J;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p195W6.C5457x;
import p210Y3.C5755l;
import p247c4.C6496e;
import p247c4.C6499h;
import p247c4.C6512u;
import p247c4.CallableC6498g;
import p256d4.AbstractC6842i;
import p293h7.AbstractC7719z;
import p322k7.AbstractC9502Z;
import p322k7.C9491N;
import p322k7.C9493P;
import p322k7.C9532o0;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;
import p331l7.AbstractC10071c;

/* renamed from: k5.C6 */
/* loaded from: classes3.dex */
public final class C9019C6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37750q;

    /* renamed from: r */
    public /* synthetic */ Object f37751r;

    /* renamed from: s */
    public final /* synthetic */ EnumC9062H4 f37752s;

    /* renamed from: t */
    public final /* synthetic */ Context f37753t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9019C6(EnumC9062H4 enumC9062H4, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37752s = enumC9062H4;
        this.f37753t = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9019C6) mo4m((InterfaceC2717d) obj2, (InterfaceC9519i) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9019C6 c9019c6 = new C9019C6(this.f37752s, this.f37753t, interfaceC2717d);
        c9019c6.f37751r = obj;
        return c9019c6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C0900B c0900b;
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37750q;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b2;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC9519i interfaceC9519i = (InterfaceC9519i) this.f37751r;
        EnumC9062H4 enumC9062H4 = this.f37752s;
        List m7871M = AbstractC4759u.m7871M("frog-offline-" + enumC9062H4.f37946m);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        AbstractC1154w.m2361v0(arrayList3, m7871M);
        AbstractC1154w.m2361v0(arrayList4, AbstractC1148q.m2345h0(EnumC4493I.f17389m, EnumC4493I.f17393q, EnumC4493I.f17390n, EnumC4493I.f17392p));
        if (arrayList.isEmpty() && arrayList2.isEmpty() && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            throw new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
        }
        Context context = this.f37753t;
        C4757s m7851g = C4757s.m7851g(context);
        C6499h mo10824n = m7851g.f18820c.mo10824n();
        AbstractC7719z abstractC7719z = (AbstractC7719z) m7851g.f18821d.f26250b;
        ArrayList arrayList5 = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
        if (arrayList4.isEmpty()) {
            c0900b = c0900b2;
            str = " WHERE";
        } else {
            c0900b = c0900b2;
            ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
            int size = arrayList4.size();
            for (int i9 = 0; i9 < size; i9++) {
                arrayList6.add(Integer.valueOf(AbstractC3488b.m6393e0((EnumC4493I) arrayList4.get(i9))));
            }
            sb.append(" WHERE state IN (");
            AbstractC6842i.m12159a(arrayList6.size(), sb);
            sb.append(")");
            arrayList5.addAll(arrayList6);
            str = " AND";
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
            int i10 = 0;
            for (int size2 = arrayList.size(); i10 < size2; size2 = size2) {
                Object obj2 = arrayList.get(i10);
                i10++;
                arrayList7.add(((UUID) obj2).toString());
            }
            sb.append(str.concat(" id IN ("));
            AbstractC6842i.m12159a(arrayList.size(), sb);
            sb.append(")");
            arrayList5.addAll(arrayList7);
            str = " AND";
        }
        if (!arrayList3.isEmpty()) {
            sb.append(str.concat(" id IN (SELECT work_spec_id FROM worktag WHERE tag IN ("));
            AbstractC6842i.m12159a(arrayList3.size(), sb);
            sb.append("))");
            arrayList5.addAll(arrayList3);
            str = " AND";
        }
        if (!arrayList2.isEmpty()) {
            sb.append(str.concat(" id IN (SELECT work_spec_id FROM workname WHERE name IN ("));
            AbstractC6842i.m12159a(arrayList2.size(), sb);
            sb.append("))");
            arrayList5.addAll(arrayList2);
        }
        sb.append(";");
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "builder.toString()");
        C6496e c6496e = new C6496e(sb2, arrayList5.toArray(new Object[0]));
        AbstractC5444k.m9028h(mo10824n, "<this>");
        AbstractC5444k.m9028h(abstractC7719z, "dispatcher");
        InterfaceC9517h m15760n = AbstractC9502Z.m15760n(AbstractC9502Z.m15754h(new C6512u(new C5755l(new C1065d(false, mo10824n.f26232a, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, new CallableC6498g(mo10824n, c6496e, 0), null)), 0)), abstractC7719z);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5455v c5455v = new C5455v();
        c5455v.f22111m = -1;
        C5457x c5457x = new C5457x();
        C1157z c1157z = C1157z.f3959m;
        c5457x.f22113m = c1157z;
        C5457x c5457x2 = new C5457x();
        c5457x2.f22113m = c1157z;
        C5457x c5457x3 = new C5457x();
        C1120B c1120b = C1120B.f3914m;
        c5457x3.f22113m = c1120b;
        C5457x c5457x4 = new C5457x();
        c5457x4.f22113m = c1120b;
        C9010B6 c9010b6 = new C9010B6(linkedHashMap, c5455v, c5457x, context, this.f37752s, c5457x2, enumC9062H4 == EnumC9062H4.f37938s ? new C5274J(context) : null, c5457x3, c5457x4, interfaceC9519i, null);
        this.f37750q = 1;
        if (interfaceC9519i instanceof C9532o0) {
            throw ((C9532o0) interfaceC9519i).f40153m;
        }
        Object m16025a = AbstractC10071c.m16025a(this, C9493P.f40062n, new C9491N(c9010b6, (InterfaceC2717d) null), interfaceC9519i, new InterfaceC9517h[]{m15760n, AbstractC9037E6.f37815c});
        if (m16025a != EnumC2975a.f10724m) {
            m16025a = c0900b;
        }
        if (m16025a != EnumC2975a.f10724m) {
            m16025a = c0900b;
        }
        return m16025a == enumC2975a ? enumC2975a : c0900b;
    }
}
