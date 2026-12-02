package p437y4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import p041E6.C0900B;
import p050F6.C1157z;
import p091K4.C2435g1;
import p091K4.C2477j1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: y4.E0 */
/* loaded from: classes3.dex */
public final class C12128E0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C12221l1 f51167q;

    /* renamed from: r */
    public final /* synthetic */ int f51168r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12128E0(C12221l1 c12221l1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51167q = c12221l1;
        this.f51168r = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12128E0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12128E0(this.f51167q, this.f51168r, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a1 A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C2477j1 c2477j1;
        Integer m19051h;
        Integer m19051h2;
        Integer m19051h3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C2435g1 c2435g1 = this.f51167q.f51592e;
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://api.aniskip.com/v2/relation-rules/" + this.f51168r);
        c12472f.m19715e("Accept", "application/json");
        C12476J m2010f = c2435g1.f8819a.m19710b(c12472f.m19712b()).m2010f();
        C1157z c1157z = C1157z.f3959m;
        int i8 = m2010f.f52603p;
        if (i8 == 404) {
            m2010f.close();
            return c1157z;
        }
        try {
            if (!m2010f.m19739e()) {
                throw new IOException("AniSkip HTTP " + i8);
            }
            C11862s c11862s = c2435g1.f8820b;
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            ArrayList arrayList = null;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            C11869z m19053j = AbstractC11858o.m19053j(c11862s.m19040d(m19744m));
            m2010f.close();
            AbstractC11857n abstractC11857n = (AbstractC11857n) m19053j.get("found");
            if (abstractC11857n != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n)), Boolean.TRUE) : false) {
                AbstractC11857n abstractC11857n2 = (AbstractC11857n) m19053j.get("rules");
                if (abstractC11857n2 != null) {
                    C11849f m19052i = AbstractC11858o.m19052i(abstractC11857n2);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = m19052i.f50146m.iterator();
                    while (it.hasNext()) {
                        C11869z m19053j2 = AbstractC11858o.m19053j((AbstractC11857n) it.next());
                        AbstractC11857n abstractC11857n3 = (AbstractC11857n) m19053j2.get("from");
                        if (abstractC11857n3 != null) {
                            C11869z m19053j3 = AbstractC11858o.m19053j(abstractC11857n3);
                            AbstractC11857n abstractC11857n4 = (AbstractC11857n) m19053j2.get("to");
                            if (abstractC11857n4 != null) {
                                C11869z m19053j4 = AbstractC11858o.m19053j(abstractC11857n4);
                                AbstractC11857n abstractC11857n5 = (AbstractC11857n) m19053j3.get("start");
                                if (abstractC11857n5 != null && (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n5))) != null) {
                                    int intValue = m19051h.intValue();
                                    AbstractC11857n abstractC11857n6 = (AbstractC11857n) m19053j3.get("end");
                                    Integer m19051h4 = abstractC11857n6 != null ? AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n6)) : null;
                                    AbstractC11857n abstractC11857n7 = (AbstractC11857n) m19053j4.get("malId");
                                    if (abstractC11857n7 != null && (m19051h2 = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n7))) != null) {
                                        int intValue2 = m19051h2.intValue();
                                        AbstractC11857n abstractC11857n8 = (AbstractC11857n) m19053j4.get("start");
                                        if (abstractC11857n8 != null && (m19051h3 = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n8))) != null) {
                                            int intValue3 = m19051h3.intValue();
                                            AbstractC11857n abstractC11857n9 = (AbstractC11857n) m19053j4.get("end");
                                            c2477j1 = new C2477j1(intValue, m19051h4, intValue2, intValue3, abstractC11857n9 != null ? AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n9)) : null);
                                            if (c2477j1 == null) {
                                                arrayList2.add(c2477j1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c2477j1 = null;
                        if (c2477j1 == null) {
                        }
                    }
                    arrayList = arrayList2;
                }
                if (arrayList != null) {
                    return arrayList;
                }
            }
            return c1157z;
        } finally {
        }
    }
}
