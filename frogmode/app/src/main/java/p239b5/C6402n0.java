package p239b5;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p100L4.C2804E;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p277g0.C7368u;
import p282g5.AbstractC7501g;
import p293h7.InterfaceC7631D;
import p359p0.C10532h;

/* renamed from: b5.n0 */
/* loaded from: classes3.dex */
public final class C6402n0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f25841q;

    /* renamed from: r */
    public Context f25842r;

    /* renamed from: s */
    public C7368u f25843s;

    /* renamed from: t */
    public Iterator f25844t;

    /* renamed from: u */
    public C2804E f25845u;

    /* renamed from: v */
    public int f25846v;

    /* renamed from: w */
    public final /* synthetic */ View f25847w;

    /* renamed from: x */
    public final /* synthetic */ Map f25848x;

    /* renamed from: y */
    public final /* synthetic */ C7368u f25849y;

    /* renamed from: z */
    public final /* synthetic */ Context f25850z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6402n0(View view, Map map, C7368u c7368u, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f25847w = view;
        this.f25848x = map;
        this.f25849y = c7368u;
        this.f25850z = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6402n0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6402n0(this.f25847w, this.f25848x, this.f25849y, this.f25850z, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00c2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x00bc -> B:5:0x00be). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7368u c7368u;
        Iterator it;
        C7368u c7368u2;
        Context context;
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f25846v;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            View view = this.f25847w;
            long m6332g = AbstractC3487a.m6332g(view.getRootView().getWidth(), view.getRootView().getHeight());
            if (((int) (m6332g >> 32)) > 0 && ((int) (4294967295L & m6332g)) > 0) {
                List m2295G0 = AbstractC1147p.m2295G0(this.f25848x.values());
                ArrayList arrayList = new ArrayList();
                Iterator it2 = m2295G0.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    c7368u = this.f25849y;
                    if (!hasNext) {
                        break;
                    }
                    Object next = it2.next();
                    C2804E c2804e = (C2804E) next;
                    if (c2804e.f9904b != null && !c7368u.containsKey(c2804e)) {
                        arrayList.add(next);
                    }
                }
                it = arrayList.iterator();
                c7368u2 = c7368u;
                context = this.f25850z;
                j8 = m6332g;
                if (it.hasNext()) {
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j9 = this.f25841q;
        C2804E c2804e2 = this.f25845u;
        Iterator it3 = this.f25844t;
        C7368u c7368u3 = this.f25843s;
        Context context2 = this.f25842r;
        AbstractC4759u.m7881Y(obj);
        it = it3;
        c7368u2 = c7368u3;
        long j10 = j9;
        context = context2;
        Object m13018g = obj;
        C10532h c10532h = (C10532h) m13018g;
        if (c10532h != null) {
            c7368u2.put(c2804e2, c10532h);
        }
        j8 = j10;
        if (it.hasNext()) {
            C2804E c2804e3 = (C2804E) it.next();
            String str = c2804e3.f9904b;
            AbstractC5444k.m9025e(str);
            this.f25842r = context;
            this.f25843s = c7368u2;
            this.f25844t = it;
            this.f25845u = c2804e3;
            this.f25841q = j8;
            this.f25846v = 1;
            m13018g = AbstractC7501g.m13018g(context, str, j8, c2804e3.f9905c, c2804e3.f9906d, this);
            if (m13018g == enumC2975a) {
                return enumC2975a;
            }
            j10 = j8;
            c2804e2 = c2804e3;
            C10532h c10532h2 = (C10532h) m13018g;
            if (c10532h2 != null) {
            }
            j8 = j10;
            if (it.hasNext()) {
            }
        }
        return c0900b;
    }
}
