package p320k5;

import android.content.Context;
import android.os.Build;
import com.frogmode.skeleton.OfflineMediaWorker;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p166T3.C4494J;
import p166T3.C4503d;
import p166T3.C4522w;
import p166T3.C4523x;
import p166T3.EnumC4493I;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p256d4.AbstractC6842i;
import p256d4.C6841h;
import p266e7.AbstractC7034a;
import p287h1.C7537k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p375q7.C10725c;
import p423w7.C11862s;

/* renamed from: k5.A6 */
/* loaded from: classes3.dex */
public final class C9001A6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10725c f37684q;

    /* renamed from: r */
    public C9462y6 f37685r;

    /* renamed from: s */
    public Context f37686s;

    /* renamed from: t */
    public int f37687t;

    /* renamed from: u */
    public final /* synthetic */ C9462y6 f37688u;

    /* renamed from: v */
    public final /* synthetic */ Context f37689v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9001A6(InterfaceC2717d interfaceC2717d, Context context, C9462y6 c9462y6) {
        super(2, interfaceC2717d);
        this.f37688u = c9462y6;
        this.f37689v = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9001A6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9001A6(interfaceC2717d, this.f37689v, this.f37688u);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c8, code lost:
    
        if (p320k5.AbstractC9037E6.m15136e(r3, r4.m15701d()) == null) goto L37;
     */
    /* JADX WARN: Finally extract failed */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        C9462y6 c9462y6;
        Context context;
        Object value;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37687t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c10725c = AbstractC9037E6.f37814b;
            this.f37684q = c10725c;
            c9462y6 = this.f37688u;
            this.f37685r = c9462y6;
            Context context2 = this.f37689v;
            this.f37686s = context2;
            this.f37687t = 1;
            if (c10725c.m17199d(this) == enumC2975a) {
                return enumC2975a;
            }
            context = context2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.f37686s;
            c9462y6 = this.f37685r;
            c10725c = this.f37684q;
            AbstractC4759u.m7881Y(obj);
        }
        C10725c c10725c2 = c10725c;
        try {
            if (c9462y6.f39951e.isEmpty() || c9462y6.m15699b()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            C9462y6 m15698a = C9462y6.m15698a(c9462y6, null, null, System.currentTimeMillis(), 0, 959);
            AbstractC5444k.m9028h(context, "context");
            C4757s m7851g = C4757s.m7851g(context);
            String str = "offline-" + m15698a.m15700c();
            List list = (List) AbstractC6842i.m12161c(m7851g.f18820c, m7851g.f18821d, str).f31026n.get();
            AbstractC5444k.m9025e(list);
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!((C4494J) it.next()).f17397b.m7548a()) {
                        break;
                    }
                }
            }
            if (m15698a.f39955i == null && m15698a.f39952f == 0) {
                C11862s c11862s = AbstractC9037E6.f37813a;
            }
            C4523x c4523x = (C4523x) ((C4522w) ((C4522w) ((C4522w) new C4522w(OfflineMediaWorker.class).m7550a(str)).m7550a("frog-offline-" + m15698a.f39947a)).m7553f(new C4503d(new C6841h(null), 2, false, false, false, false, -1L, -1L, Build.VERSION.SDK_INT >= 24 ? AbstractC1147p.m2337w1(new LinkedHashSet()) : C1120B.f3914m))).m7551b();
            C11862s c11862s2 = AbstractC9037E6.f37813a;
            File m15141j = AbstractC9037E6.m15141j(context, c4523x.f17412a);
            File parentFile = m15141j.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            C11862s c11862s3 = AbstractC9037E6.f37813a;
            c11862s3.getClass();
            AbstractC4000l.m7140B0(m15141j, c11862s3.m19039c(C9462y6.Companion.serializer(), m15698a), AbstractC7034a.f28352a);
            try {
                ((C7537k) m7851g.m7549a(str, 2, c4523x).f17374a).get();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((C4494J) obj2).f17397b == EnumC4493I.f17392p) {
                        arrayList.add(obj2);
                    }
                }
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj3 = arrayList.get(i9);
                    i9++;
                    C11862s c11862s4 = AbstractC9037E6.f37813a;
                    AbstractC9037E6.m15141j(context, ((C4494J) obj3).f17396a).delete();
                }
                C9528m0 c9528m0 = AbstractC9037E6.f37815c;
                do {
                    value = c9528m0.getValue();
                } while (!c9528m0.m15771h(value, new Integer(((Number) value).intValue() + 1)));
                c10725c2.m17201f(null);
                return C0900B.f3255a;
            } catch (Exception e3) {
                m15141j.delete();
                throw e3;
            }
        } catch (Throwable th) {
            c10725c2.m17201f(null);
            throw th;
        }
    }
}
