package p248c5;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p050F6.C1144m;
import p050F6.C1157z;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p193W4.C5370l1;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;
import p228a5.C5963W;
import p241b7.C6433e;
import p241b7.C6434f;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: c5.f */
/* loaded from: classes3.dex */
public final class C6541f {

    /* renamed from: a */
    public final AbstractC3103i f26418a;

    /* renamed from: b */
    public final AbstractC5851d f26419b;

    /* renamed from: c */
    public final InterfaceC5042c f26420c;

    /* renamed from: d */
    public final InterfaceC5042c f26421d;

    /* renamed from: e */
    public final int f26422e;

    /* renamed from: f */
    public final C10725c f26423f;

    /* renamed from: g */
    public int f26424g;

    /* renamed from: h */
    public final LinkedHashSet f26425h;

    /* renamed from: i */
    public final LinkedHashSet f26426i;

    /* renamed from: j */
    public final C1144m f26427j;

    /* renamed from: k */
    public final C1144m f26428k;

    /* renamed from: l */
    public boolean f26429l;

    /* renamed from: m */
    public int f26430m;

    /* renamed from: n */
    public Integer f26431n;

    /* JADX WARN: Multi-variable type inference failed */
    public C6541f(InterfaceC5044e interfaceC5044e, int i8, C5963W c5963w, C6528K c6528k, int i9) {
        C5850c c5850c = AbstractC5851d.f23061m;
        c5963w = (i9 & 8) != 0 ? new C5963W(9) : c5963w;
        c6528k = (i9 & 16) != 0 ? null : c6528k;
        this.f26418a = (AbstractC3103i) interfaceC5044e;
        this.f26419b = c5850c;
        this.f26420c = c5963w;
        this.f26421d = c6528k;
        this.f26422e = 3;
        this.f26423f = new C10725c();
        this.f26424g = i8 < 1 ? 1 : i8;
        this.f26425h = new LinkedHashSet();
        this.f26426i = new LinkedHashSet();
        this.f26427j = new C1144m();
        this.f26428k = new C1144m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x005f, code lost:
    
        if (r12.m17199d(r0) == r1) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d3 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:15:0x00cb, B:17:0x00d3, B:24:0x00b2, B:26:0x00b8, B:34:0x0047, B:35:0x0083, B:37:0x0087, B:38:0x00aa), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:15:0x00cb, B:17:0x00d3, B:24:0x00b2, B:26:0x00b8, B:34:0x0047, B:35:0x0083, B:37:0x0087, B:38:0x00aa), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:15:0x00cb, B:17:0x00d3, B:24:0x00b2, B:26:0x00b8, B:34:0x0047, B:35:0x0083, B:37:0x0087, B:38:0x00aa), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0076 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #0 {all -> 0x00a7, blocks: (B:41:0x0063, B:43:0x0069, B:45:0x006d, B:49:0x0076), top: B:40:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r11v0, types: [c5.f] */
    /* JADX WARN: Type inference failed for: r2v14, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b6 -> B:15:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c7 -> B:14:0x00c9). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11522a(AbstractC3097c abstractC3097c) {
        C6538c c6538c;
        int i8;
        ?? r8;
        C10725c c10725c;
        InterfaceC10723a interfaceC10723a;
        int i9;
        int i10;
        Media media;
        try {
            try {
                if (abstractC3097c instanceof C6538c) {
                    c6538c = (C6538c) abstractC3097c;
                    int i11 = c6538c.f26410u;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c6538c.f26410u = i11 - Integer.MIN_VALUE;
                        Object obj = c6538c.f26408s;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c6538c.f26410u;
                        LinkedHashSet linkedHashSet = this.f26426i;
                        int i12 = 0;
                        C1144m c1144m = this.f26427j;
                        r8 = 2;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj);
                            c10725c = this.f26423f;
                            c6538c.f26405p = c10725c;
                            c6538c.f26410u = 1;
                        } else if (i8 == 1) {
                            ?? r22 = c6538c.f26405p;
                            AbstractC4759u.m7881Y(obj);
                            c10725c = r22;
                        } else if (i8 == 2) {
                            interfaceC10723a = c6538c.f26405p;
                            AbstractC4759u.m7881Y(obj);
                            media = (Media) obj;
                            if (media != null) {
                                linkedHashSet.add(new Integer(media.getId()));
                                this.f26431n = new Integer(media.getId());
                                this.f26430m++;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return media;
                            }
                            this.f26430m++;
                            i10 = 4;
                            if (i12 >= i10) {
                            }
                        } else {
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i13 = c6538c.f26407r;
                            int i14 = c6538c.f26406q;
                            interfaceC10723a = c6538c.f26405p;
                            AbstractC4759u.m7881Y(obj);
                            i10 = i14;
                            i12 = i13;
                            Media media2 = (Media) c1144m.m2258t();
                            if (media2 == null) {
                                linkedHashSet.add(new Integer(media2.getId()));
                                this.f26431n = new Integer(media2.getId());
                                media = media2;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return media;
                            }
                            i12++;
                            if (i12 >= i10) {
                                media = null;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return media;
                            }
                            if (c1144m.isEmpty()) {
                                c6538c.f26405p = interfaceC10723a;
                                c6538c.f26406q = i10;
                                c6538c.f26407r = i12;
                                c6538c.f26410u = 3;
                                if (m11524c(c6538c) != enumC2975a) {
                                    i13 = i12;
                                    i14 = i10;
                                    i10 = i14;
                                    i12 = i13;
                                }
                                return enumC2975a;
                            }
                            Media media22 = (Media) c1144m.m2258t();
                            if (media22 == null) {
                            }
                        }
                        if (!(this.f26421d == null && (i9 = this.f26422e) > 0 && this.f26430m % i9 == i9 - 1)) {
                            c6538c.f26405p = c10725c;
                            c6538c.f26410u = 2;
                            Object m11523b = m11523b(c6538c);
                            if (m11523b != enumC2975a) {
                                interfaceC10723a = c10725c;
                                obj = m11523b;
                                media = (Media) obj;
                                if (media != null) {
                                }
                                this.f26430m++;
                                i10 = 4;
                                if (i12 >= i10) {
                                }
                            }
                            return enumC2975a;
                        }
                        interfaceC10723a = c10725c;
                        this.f26430m++;
                        i10 = 4;
                        if (i12 >= i10) {
                        }
                    }
                }
                if (!(this.f26421d == null && (i9 = this.f26422e) > 0 && this.f26430m % i9 == i9 - 1)) {
                }
            } catch (Throwable th) {
                r8 = c10725c;
                th = th;
                ((C10725c) r8).m17201f(null);
                throw th;
            }
            if (i8 != 0) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        c6538c = new C6538c(this, abstractC3097c);
        Object obj2 = c6538c.f26408s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c6538c.f26410u;
        LinkedHashSet linkedHashSet2 = this.f26426i;
        int i122 = 0;
        C1144m c1144m2 = this.f26427j;
        r8 = 2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:51|52))(2:53|(1:62)(6:55|(2:59|(1:61))|39|(3:42|(2:44|45)(1:46)|40)|47|48))|11|12|(11:18|(1:20)|21|(4:24|(3:29|30|31)|32|22)|35|36|(1:38)(1:49)|39|(1:40)|47|48)(1:16)))|65|6|7|(0)(0)|11|12|(1:14)|18|(0)|21|(1:22)|35|36|(0)(0)|39|(1:40)|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x002b, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0054, code lost:
    
        r9 = p174U3.AbstractC4759u.m7903z(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11523b(AbstractC3097c abstractC3097c) {
        C6539d c6539d;
        int i8;
        C1144m c1144m;
        Object m7903z;
        Throwable m1988a;
        ArrayList arrayList;
        if (abstractC3097c instanceof C6539d) {
            c6539d = (C6539d) abstractC3097c;
            int i9 = c6539d.f26413r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c6539d.f26413r = i9 - Integer.MIN_VALUE;
                Object obj = c6539d.f26411p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c6539d.f26413r;
                LinkedHashSet linkedHashSet = this.f26426i;
                c1144m = this.f26428k;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC5042c interfaceC5042c = this.f26421d;
                    if (interfaceC5042c == null) {
                        return null;
                    }
                    if (c1144m.isEmpty() && !this.f26429l) {
                        c6539d.f26413r = 1;
                        obj = interfaceC5042c.mo350c(c6539d);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    while (!c1144m.isEmpty()) {
                        Media media = (Media) c1144m.removeFirst();
                        if (!linkedHashSet.contains(new Integer(media.getId()))) {
                            return media;
                        }
                    }
                    return null;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m7903z = (List) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                C1157z c1157z = C1157z.f3959m;
                if (m7903z instanceof C0913l) {
                    m7903z = c1157z;
                }
                arrayList = new ArrayList();
                for (Object obj2 : (Iterable) m7903z) {
                    Media media2 = (Media) obj2;
                    if (!linkedHashSet.contains(new Integer(media2.getId())) && !((Boolean) this.f26420c.mo350c(media2)).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    c1144m.addAll(arrayList);
                } else {
                    this.f26429l = true;
                }
                while (!c1144m.isEmpty()) {
                }
                return null;
            }
        }
        c6539d = new C6539d(this, abstractC3097c);
        Object obj3 = c6539d.f26411p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c6539d.f26413r;
        LinkedHashSet linkedHashSet2 = this.f26426i;
        c1144m = this.f26428k;
        if (i8 != 0) {
        }
        m7903z = (List) obj3;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
        }
        C1157z c1157z2 = C1157z.f3959m;
        if (m7903z instanceof C0913l) {
        }
        arrayList = new ArrayList();
        while (r9.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
        while (!c1144m.isEmpty()) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r8v1, types: [M6.i, V6.e] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11524c(AbstractC3097c abstractC3097c) {
        C6540e c6540e;
        int i8;
        int i9;
        boolean isEmpty;
        if (abstractC3097c instanceof C6540e) {
            c6540e = (C6540e) abstractC3097c;
            int i10 = c6540e.f26417s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6540e.f26417s = i10 - Integer.MIN_VALUE;
                Object obj = c6540e.f26415q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c6540e.f26417s;
                LinkedHashSet linkedHashSet = this.f26426i;
                LinkedHashSet linkedHashSet2 = this.f26425h;
                AbstractC5851d abstractC5851d = this.f26419b;
                int i11 = 0;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (linkedHashSet2.size() >= this.f26424g) {
                        linkedHashSet2.clear();
                        linkedHashSet.clear();
                        this.f26429l = false;
                    }
                    C6434f c6434f = new C6434f(1, this.f26424g, 1);
                    ArrayList arrayList = new ArrayList();
                    C6433e it = c6434f.iterator();
                    while (it.f25940o) {
                        Object next = it.next();
                        if (!linkedHashSet2.contains(new Integer(((Number) next).intValue()))) {
                            arrayList.add(next);
                        }
                    }
                    int intValue = ((Number) AbstractC1147p.m2319e1(arrayList, abstractC5851d)).intValue();
                    Integer num = new Integer(intValue);
                    c6540e.f26414p = intValue;
                    c6540e.f26417s = 1;
                    Object mo3i = this.f26418a.mo3i(num, c6540e);
                    if (mo3i == enumC2975a) {
                        return enumC2975a;
                    }
                    i9 = intValue;
                    obj = mo3i;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i9 = c6540e.f26414p;
                    AbstractC4759u.m7881Y(obj);
                }
                List list = (List) obj;
                isEmpty = list.isEmpty();
                C0900B c0900b = C0900B.f3255a;
                if (isEmpty) {
                    linkedHashSet2.add(new Integer(i9));
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (!linkedHashSet.contains(new Integer(((Media) obj2).getId()))) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    while (i11 < size) {
                        Object obj3 = arrayList2.get(i11);
                        i11++;
                        if (!((Boolean) this.f26420c.mo350c(obj3)).booleanValue()) {
                            arrayList3.add(obj3);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        arrayList2 = arrayList3;
                    }
                    List m2351n0 = AbstractC1148q.m2351n0(arrayList2, abstractC5851d);
                    C1144m c1144m = this.f26427j;
                    c1144m.addAll(m2351n0);
                    if (c1144m.f3951o > 1) {
                        int id = ((Media) c1144m.first()).getId();
                        Integer num2 = this.f26431n;
                        if (num2 != null && id == num2.intValue()) {
                            c1144m.addLast(c1144m.removeFirst());
                        }
                    }
                } else {
                    int i12 = i9 - 1;
                    if (i12 < 1) {
                        i12 = 1;
                    }
                    this.f26424g = i12;
                    AbstractC1154w.m2365z0(linkedHashSet2, new C5370l1(4, this));
                    if (i9 == 1) {
                        linkedHashSet2.add(new Integer(i9));
                        return c0900b;
                    }
                }
                return c0900b;
            }
        }
        c6540e = new C6540e(this, abstractC3097c);
        Object obj4 = c6540e.f26415q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c6540e.f26417s;
        LinkedHashSet linkedHashSet3 = this.f26426i;
        LinkedHashSet linkedHashSet22 = this.f26425h;
        AbstractC5851d abstractC5851d2 = this.f26419b;
        int i112 = 0;
        if (i8 != 0) {
        }
        List list2 = (List) obj4;
        isEmpty = list2.isEmpty();
        C0900B c0900b2 = C0900B.f3255a;
        if (isEmpty) {
        }
        return c0900b2;
    }
}
