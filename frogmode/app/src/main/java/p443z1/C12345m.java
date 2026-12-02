package p443z1;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.C5453t;
import p195W6.C5457x;
import p247c4.C6507p;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: z1.m */
/* loaded from: classes.dex */
public final class C12345m extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public Object f52130q;

    /* renamed from: r */
    public Serializable f52131r;

    /* renamed from: s */
    public Object f52132s;

    /* renamed from: t */
    public Object f52133t;

    /* renamed from: u */
    public Iterator f52134u;

    /* renamed from: v */
    public int f52135v;

    /* renamed from: w */
    public int f52136w;

    /* renamed from: x */
    public final /* synthetic */ C12309L f52137x;

    /* renamed from: y */
    public final /* synthetic */ C6507p f52138y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12345m(C12309L c12309l, C6507p c6507p, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f52137x = c12309l;
        this.f52138y = c6507p;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        return new C12345m(this.f52137x, this.f52138y, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC10723a c10725c;
        C5453t c5453t;
        C5457x c5457x;
        C5457x c5457x2;
        Iterator it;
        InterfaceC10723a interfaceC10723a;
        C5453t c5453t2;
        C5457x c5457x3;
        C12344l c12344l;
        C10725c c10725c2;
        C5457x c5457x4;
        C5453t c5453t3;
        Object obj2;
        Object obj3;
        Integer m19567a;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f52136w;
        C6507p c6507p = this.f52138y;
        C12309L c12309l = this.f52137x;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            c10725c = new C10725c();
            c5453t = new C5453t();
            c5457x = new C5457x();
            this.f52130q = c10725c;
            this.f52131r = c5453t;
            this.f52132s = c5457x;
            this.f52133t = c5457x;
            this.f52136w = 1;
            obj = C12309L.m19554f(c12309l, true, this);
            if (obj != enumC2975a) {
                c5457x2 = c5457x;
            }
            return enumC2975a;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = this.f52135v;
                    obj3 = this.f52130q;
                    AbstractC4759u.m7881Y(obj);
                    return new C12331e(obj3, i8, ((Number) obj).intValue());
                }
                Object obj4 = (InterfaceC10723a) this.f52132s;
                c5457x4 = (C5457x) this.f52131r;
                c5453t3 = (C5453t) this.f52130q;
                AbstractC4759u.m7881Y(obj);
                obj2 = obj4;
                try {
                    c5453t3.f22109m = true;
                    ((C10725c) obj2).m17201f(null);
                    obj3 = c5457x4.f22113m;
                    int hashCode = obj3 == null ? obj3.hashCode() : 0;
                    C12332e0 m19555g = c12309l.m19555g();
                    this.f52130q = obj3;
                    this.f52131r = null;
                    this.f52132s = null;
                    this.f52135v = hashCode;
                    this.f52136w = 4;
                    m19567a = m19555g.m19567a();
                    if (m19567a != enumC2975a) {
                        i8 = hashCode;
                        obj = m19567a;
                        return new C12331e(obj3, i8, ((Number) obj).intValue());
                    }
                    return enumC2975a;
                } catch (Throwable th) {
                    ((C10725c) obj2).m17201f(null);
                    throw th;
                }
            }
            it = this.f52134u;
            c12344l = (C12344l) this.f52133t;
            c5457x3 = (C5457x) this.f52132s;
            c5453t2 = (C5453t) this.f52131r;
            interfaceC10723a = (InterfaceC10723a) this.f52130q;
            AbstractC4759u.m7881Y(obj);
            while (it.hasNext()) {
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) it.next();
                this.f52130q = interfaceC10723a;
                this.f52131r = c5453t2;
                this.f52132s = c5457x3;
                this.f52133t = c12344l;
                this.f52134u = it;
                this.f52136w = 2;
                if (interfaceC5044e.mo3i(c12344l, this) == enumC2975a) {
                    break;
                }
            }
            c5457x2 = c5457x3;
            c5453t = c5453t2;
            c10725c = interfaceC10723a;
            c6507p.f26251c = null;
            this.f52130q = c5453t;
            this.f52131r = c5457x2;
            this.f52132s = c10725c;
            this.f52133t = null;
            this.f52134u = null;
            this.f52136w = 3;
            c10725c2 = (C10725c) c10725c;
            if (c10725c2.m17199d(this) != enumC2975a) {
                c5457x4 = c5457x2;
                c5453t3 = c5453t;
                obj2 = c10725c2;
                c5453t3.f22109m = true;
                ((C10725c) obj2).m17201f(null);
                obj3 = c5457x4.f22113m;
                if (obj3 == null) {
                }
                C12332e0 m19555g2 = c12309l.m19555g();
                this.f52130q = obj3;
                this.f52131r = null;
                this.f52132s = null;
                this.f52135v = hashCode;
                this.f52136w = 4;
                m19567a = m19555g2.m19567a();
                if (m19567a != enumC2975a) {
                }
            }
            return enumC2975a;
        }
        c5457x = (C5457x) this.f52133t;
        c5457x2 = (C5457x) this.f52132s;
        c5453t = (C5453t) this.f52131r;
        c10725c = (InterfaceC10723a) this.f52130q;
        AbstractC4759u.m7881Y(obj);
        c5457x.f22113m = ((C12331e) obj).f52090b;
        C12344l c12344l2 = new C12344l(c10725c, c5453t, c5457x2, c12309l);
        List list = (List) c6507p.f26251c;
        if (list != null) {
            it = list.iterator();
            interfaceC10723a = c10725c;
            c5453t2 = c5453t;
            c5457x3 = c5457x2;
            c12344l = c12344l2;
            while (it.hasNext()) {
            }
            c5457x2 = c5457x3;
            c5453t = c5453t2;
            c10725c = interfaceC10723a;
        }
        c6507p.f26251c = null;
        this.f52130q = c5453t;
        this.f52131r = c5457x2;
        this.f52132s = c10725c;
        this.f52133t = null;
        this.f52134u = null;
        this.f52136w = 3;
        c10725c2 = (C10725c) c10725c;
        if (c10725c2.m17199d(this) != enumC2975a) {
        }
        return enumC2975a;
    }
}
