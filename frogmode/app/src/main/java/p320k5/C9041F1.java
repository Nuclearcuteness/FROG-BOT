package p320k5;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p300i5.C7903K8;

/* renamed from: k5.F1 */
/* loaded from: classes3.dex */
public final class C9041F1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public List f37826q;

    /* renamed from: r */
    public long f37827r;

    /* renamed from: s */
    public int f37828s;

    /* renamed from: t */
    public /* synthetic */ Object f37829t;

    /* renamed from: u */
    public final /* synthetic */ C9193W1 f37830u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9041F1(C9193W1 c9193w1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37830u = c9193w1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9041F1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9041F1 c9041f1 = new C9041F1(this.f37830u, interfaceC2717d);
        c9041f1.f37829t = obj;
        return c9041f1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x00bb, code lost:
    
        if (p320k5.C9193W1.m15332c(r12, r0, r18) == r6) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x01ca  */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v15, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        List list;
        long j8;
        Iterator it;
        Object obj2;
        C9050G1 c9050g1;
        ?? r22;
        Object m7903z2;
        long j9;
        long j10;
        C9050G1 c9050g12;
        int i8 = 0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f37828s;
        C0900B c0900b = C0900B.f3255a;
        C1157z c1157z = C1157z.f3959m;
        C9193W1 c9193w1 = this.f37830u;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f37829t;
            c9193w1.getClass();
            try {
                File file = new File(c9193w1.f38728b.getFilesDir(), "frogmode/adult-first-paint-v1.json");
                if (!file.isFile()) {
                    file = null;
                }
                List m15382a = file != null ? AbstractC9220Z1.m15382a(AbstractC4000l.m7148y0(file)) : null;
                if (m15382a == null) {
                    m15382a = c1157z;
                }
                List list2 = m15382a;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(C9193W1.m15339t((C9132P2) it2.next()));
                }
                int m15336j = C9193W1.m15336j(arrayList);
                m7903z = arrayList;
                if (m15336j != 3) {
                    m7903z = null;
                }
                if (m7903z == null) {
                    m7903z = c1157z;
                }
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            boolean z8 = m7903z instanceof C0913l;
            Object obj3 = m7903z;
            if (z8) {
                obj3 = c1157z;
            }
            list = (List) obj3;
            if (C9193W1.m15336j(list) == 3) {
                this.f37829t = interfaceC7631D;
                this.f37826q = list;
                this.f37828s = 1;
            }
            List list3 = list;
            File m15343h = c9193w1.m15343h();
            Context context = c9193w1.f38728b;
            j8 = 900000;
            List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(AbstractC6904o.m12205r0(AbstractC6904o.m12213z0(m15343h, new File(context.getFilesDir(), "frogmode/adult-catalog-v4.json"), new File(context.getCacheDir(), "frogmode/adult-catalog-v3.json")), C9086K1.f38109u), new C9032E1(c9193w1, i8)));
            it = m12199B0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = it.next();
                    C9050G1 c9050g13 = (C9050G1) obj2;
                    if (AbstractC5444k.m9023c(c9050g13.f37884b, m15343h) && C9193W1.m15336j(c9050g13.f37883a) == 3) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            c9050g1 = (C9050G1) obj2;
            if (c9050g1 == null) {
                C9050G1 c9050g14 = (C9050G1) AbstractC1147p.m2312X0(m12199B0, new C7903K8(6, new C7903K8(5, c9193w1)));
                if (c9050g14 == null) {
                    c9050g14 = new C9050G1(c1157z, null);
                }
                c9050g1 = c9050g14;
            }
            r22 = c9050g1.f37883a;
            if (!r22.isEmpty()) {
                return c0900b;
            }
            File m15343h2 = c9193w1.m15343h();
            File file2 = c9050g1.f37884b;
            if (AbstractC5444k.m9023c(file2, m15343h2)) {
                try {
                    m7903z2 = Boolean.valueOf(AbstractC7049p.m12340O0(AbstractC4000l.m7148y0(file2), "THUMBNUM", true));
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                Object obj4 = Boolean.FALSE;
                if (m7903z2 instanceof C0913l) {
                    m7903z2 = obj4;
                }
                if (((Boolean) m7903z2).booleanValue()) {
                    C9193W1.m15334e(c9193w1, r22);
                    if (file2 != null || !file2.equals(c9193w1.m15343h()) || C9193W1.m15336j(r22) != 3) {
                        file2 = null;
                    }
                    if (file2 == null) {
                        j9 = System.currentTimeMillis() - file2.lastModified();
                        if (j9 < 0) {
                            j9 = 0;
                        }
                    } else {
                        j9 = 900000;
                    }
                    if (!r22.equals(list3)) {
                        this.f37829t = c9050g1;
                        this.f37826q = null;
                        this.f37827r = j9;
                        this.f37828s = 2;
                        if (C9193W1.m15332c(c9193w1, r22, this) != enumC2975a) {
                            j10 = j9;
                            c9050g12 = c9050g1;
                            c9050g1 = c9050g12;
                            j9 = j10;
                        }
                        return enumC2975a;
                    }
                    if (j9 < j8) {
                    }
                    C9193W1.m15333d(c9193w1, c9050g1.f37883a);
                    return c0900b;
                }
            }
            c9193w1.m15340A(r22);
            if (file2 != null) {
            }
            file2 = null;
            if (file2 == null) {
            }
            if (!r22.equals(list3)) {
            }
            if (j9 < j8) {
            }
            C9193W1.m15333d(c9193w1, c9050g1.f37883a);
            return c0900b;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.f37827r;
            c9050g12 = (C9050G1) this.f37829t;
            AbstractC4759u.m7881Y(obj);
            j8 = 900000;
            c9050g1 = c9050g12;
            j9 = j10;
            if (j9 < j8) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - j9;
                if (elapsedRealtime < 1) {
                    elapsedRealtime = 1;
                }
                c9193w1.f38737k = elapsedRealtime;
            }
            C9193W1.m15333d(c9193w1, c9050g1.f37883a);
            return c0900b;
        }
        list = this.f37826q;
        AbstractC4759u.m7881Y(obj);
        C9193W1.m15333d(c9193w1, list);
        List list32 = list;
        File m15343h3 = c9193w1.m15343h();
        Context context2 = c9193w1.f38728b;
        j8 = 900000;
        List m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(AbstractC6904o.m12205r0(AbstractC6904o.m12213z0(m15343h3, new File(context2.getFilesDir(), "frogmode/adult-catalog-v4.json"), new File(context2.getCacheDir(), "frogmode/adult-catalog-v3.json")), C9086K1.f38109u), new C9032E1(c9193w1, i8)));
        it = m12199B02.iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        c9050g1 = (C9050G1) obj2;
        if (c9050g1 == null) {
        }
        r22 = c9050g1.f37883a;
        if (!r22.isEmpty()) {
        }
    }
}
