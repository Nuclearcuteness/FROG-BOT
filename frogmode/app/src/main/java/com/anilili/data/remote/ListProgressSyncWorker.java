package com.anilili.data.remote;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.anilili.data.model.Media;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import p008B.AbstractC0203L;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0913l;
import p041E6.C0914m;
import p091K4.C2272U0;
import p091K4.C2345Z8;
import p091K4.C2359a9;
import p091K4.C2457h9;
import p091K4.C2582q8;
import p091K4.C2596r8;
import p091K4.C2610s8;
import p091K4.C2624t8;
import p091K4.InterfaceC2373b9;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p166T3.C4516q;
import p166T3.C4517r;
import p166T3.C4518s;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4881d;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p437y4.C12221l1;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* loaded from: classes3.dex */
public final class ListProgressSyncWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListProgressSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10806d(InterfaceC2717d interfaceC2717d) {
        C2582q8 c2582q8;
        int i8;
        int m7560b;
        EnumC12436d m19628b;
        int i9;
        Exception e3;
        EnumC12436d enumC12436d;
        ListProgressSyncWorker listProgressSyncWorker;
        int i10;
        int i11;
        int i12;
        int i13;
        try {
            if (interfaceC2717d instanceof C2582q8) {
                c2582q8 = (C2582q8) interfaceC2717d;
                int i14 = c2582q8.f9296x;
                if ((i14 & Integer.MIN_VALUE) != 0) {
                    c2582q8.f9296x = i14 - Integer.MIN_VALUE;
                    Object obj = c2582q8.f9294v;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c2582q8.f9296x;
                    WorkerParameters workerParameters = this.f17473b;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        m7560b = workerParameters.f25390b.m7560b(0, "anilist_id");
                        int m7560b2 = workerParameters.f25390b.m7560b(0, "progress");
                        Integer num = new Integer(workerParameters.f25390b.m7560b(-1, "total_episodes"));
                        if (num.intValue() <= 0) {
                            num = null;
                        }
                        if (m7560b <= 0 || m7560b2 <= 0) {
                            C3057n0.f11008a.m5415e("List progress work rejected invalid id=" + m7560b + " progress=" + m7560b2);
                            return new C4516q();
                        }
                        EnumC12436d.f52427n.getClass();
                        m19628b = C12387i.m19628b();
                        if (m19628b == null) {
                            C3057n0.f11008a.m5415e(AbstractC0203L.m510k(m7560b, m7560b2, "List progress work abandoned id=", " episode=", ": signed out"));
                            return new C4518s();
                        }
                        try {
                            int ordinal = m19628b.ordinal();
                            if (ordinal == 0) {
                                c2582q8.f9292t = m19628b;
                                c2582q8.f9293u = this;
                                c2582q8.f9288p = m7560b;
                                c2582q8.f9289q = m7560b2;
                                c2582q8.f9290r = m7560b;
                                c2582q8.f9291s = m7560b2;
                                c2582q8.f9296x = 2;
                                Object m11581g = m11581g(m7560b, num, c2582q8);
                                if (m11581g != enumC2975a) {
                                    listProgressSyncWorker = this;
                                    i10 = m7560b;
                                    i11 = i10;
                                    i12 = m7560b2;
                                    obj = m11581g;
                                    i13 = i12;
                                    c2582q8.f9292t = m19628b;
                                    c2582q8.f9293u = null;
                                    c2582q8.f9288p = i10;
                                    c2582q8.f9289q = i12;
                                    c2582q8.f9296x = 3;
                                    if (listProgressSyncWorker.m11582h(i11, i13, (Integer) obj, c2582q8) != enumC2975a) {
                                    }
                                }
                            } else {
                                if (ordinal != 1) {
                                    throw new C0907f();
                                }
                                c2582q8.f9292t = m19628b;
                                c2582q8.f9288p = m7560b;
                                c2582q8.f9289q = m7560b2;
                                c2582q8.f9296x = 1;
                                if (m11583i(m7560b, m7560b2, num, c2582q8) != enumC2975a) {
                                    i9 = m7560b2;
                                    enumC12436d = m19628b;
                                    return new C4518s();
                                }
                            }
                            return enumC2975a;
                        } catch (Exception e8) {
                            i9 = m7560b2;
                            e3 = e8;
                            enumC12436d = m19628b;
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            c3057n0.m5419t(enumC12436d.f52431m + " progress sync attempt " + (workerParameters.f25391c + 1) + "/" + AbstractC4881d.m8103g(e3) + " failed id=" + m7560b + " episode=" + i9, e3);
                            EnumC12436d.f52427n.getClass();
                            if (C12387i.m19628b() == null) {
                            }
                            c3057n0.m5415e(enumC12436d.f52431m + " progress sync exhausted id=" + m7560b + " episode=" + i9);
                            return new C4518s();
                        }
                    }
                    try {
                        if (i8 == 1) {
                            i9 = c2582q8.f9289q;
                            m7560b = c2582q8.f9288p;
                            enumC12436d = c2582q8.f9292t;
                        } else {
                            if (i8 == 2) {
                                int i15 = c2582q8.f9291s;
                                int i16 = c2582q8.f9290r;
                                int i17 = c2582q8.f9289q;
                                i10 = c2582q8.f9288p;
                                ListProgressSyncWorker listProgressSyncWorker2 = c2582q8.f9293u;
                                EnumC12436d enumC12436d2 = c2582q8.f9292t;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    i13 = i15;
                                    i12 = i17;
                                    m19628b = enumC12436d2;
                                    listProgressSyncWorker = listProgressSyncWorker2;
                                    i11 = i16;
                                } catch (Exception e9) {
                                    e3 = e9;
                                    i9 = i17;
                                    m7560b = i10;
                                    enumC12436d = enumC12436d2;
                                    C3057n0 c3057n02 = C3057n0.f11008a;
                                    c3057n02.m5419t(enumC12436d.f52431m + " progress sync attempt " + (workerParameters.f25391c + 1) + "/" + AbstractC4881d.m8103g(e3) + " failed id=" + m7560b + " episode=" + i9, e3);
                                    EnumC12436d.f52427n.getClass();
                                    if (C12387i.m19628b() == null && workerParameters.f25391c + 1 < AbstractC4881d.m8103g(e3)) {
                                        return new C4517r();
                                    }
                                    c3057n02.m5415e(enumC12436d.f52431m + " progress sync exhausted id=" + m7560b + " episode=" + i9);
                                    return new C4518s();
                                }
                                try {
                                    c2582q8.f9292t = m19628b;
                                    c2582q8.f9293u = null;
                                    c2582q8.f9288p = i10;
                                    c2582q8.f9289q = i12;
                                    c2582q8.f9296x = 3;
                                    if (listProgressSyncWorker.m11582h(i11, i13, (Integer) obj, c2582q8) != enumC2975a) {
                                        i9 = i12;
                                        enumC12436d = m19628b;
                                        m7560b = i10;
                                        return new C4518s();
                                    }
                                    return enumC2975a;
                                } catch (Exception e10) {
                                    e3 = e10;
                                    i9 = i12;
                                    enumC12436d = m19628b;
                                    m7560b = i10;
                                    C3057n0 c3057n022 = C3057n0.f11008a;
                                    c3057n022.m5419t(enumC12436d.f52431m + " progress sync attempt " + (workerParameters.f25391c + 1) + "/" + AbstractC4881d.m8103g(e3) + " failed id=" + m7560b + " episode=" + i9, e3);
                                    EnumC12436d.f52427n.getClass();
                                    if (C12387i.m19628b() == null) {
                                    }
                                    c3057n022.m5415e(enumC12436d.f52431m + " progress sync exhausted id=" + m7560b + " episode=" + i9);
                                    return new C4518s();
                                }
                            }
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i9 = c2582q8.f9289q;
                            m7560b = c2582q8.f9288p;
                            enumC12436d = c2582q8.f9292t;
                        }
                        AbstractC4759u.m7881Y(obj);
                        return new C4518s();
                    } catch (Exception e11) {
                        e3 = e11;
                        C3057n0 c3057n0222 = C3057n0.f11008a;
                        c3057n0222.m5419t(enumC12436d.f52431m + " progress sync attempt " + (workerParameters.f25391c + 1) + "/" + AbstractC4881d.m8103g(e3) + " failed id=" + m7560b + " episode=" + i9, e3);
                        EnumC12436d.f52427n.getClass();
                        if (C12387i.m19628b() == null) {
                        }
                        c3057n0222.m5415e(enumC12436d.f52431m + " progress sync exhausted id=" + m7560b + " episode=" + i9);
                        return new C4518s();
                    }
                }
            }
            if (i8 != 0) {
            }
        } catch (CancellationException e12) {
            throw e12;
        }
        c2582q8 = new C2582q8(this, (AbstractC3097c) interfaceC2717d);
        Object obj2 = c2582q8.f9294v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2582q8.f9296x;
        WorkerParameters workerParameters2 = this.f17473b;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|1|(2:3|(9:5|6|7|8|(1:(1:11)(2:33|34))(2:35|(1:37)(2:38|(2:40|(1:42))(2:43|44)))|12|(1:14)(1:32)|15|(4:21|(1:23)|24|(1:30)(2:28|29))(1:19)))|48|6|7|8|(0)(0)|12|(0)(0)|15|(1:17)|21|(0)|24|(2:26|30)(1:31)) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x002a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x005d, code lost:
    
        r9 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:11:0x0026, B:12:0x004c, B:14:0x0050, B:38:0x003b, B:40:0x003f, B:43:0x0057, B:44:0x005c), top: B:8:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0035  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11581g(int i8, Integer num, AbstractC3097c abstractC3097c) {
        C2596r8 c2596r8;
        int i9;
        Object m7903z;
        Throwable m1988a;
        Integer num2;
        if (abstractC3097c instanceof C2596r8) {
            c2596r8 = (C2596r8) abstractC3097c;
            int i10 = c2596r8.f9340r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2596r8.f9340r = i10 - Integer.MIN_VALUE;
                C2596r8 c2596r82 = c2596r8;
                Object obj = c2596r82.f9338p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2596r82.f9340r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (num != null) {
                        return num;
                    }
                    C12221l1 c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    c2596r82.f9340r = 1;
                    obj = C12221l1.m19395f(c12221l1, i8, false, null, c2596r82, 6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Media media = (Media) obj;
                m7903z = media == null ? media.getEpisodes() : null;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                num2 = (Integer) m7903z;
                if (num2 == null && num2.intValue() > 0) {
                    return num2;
                }
            }
        }
        c2596r8 = new C2596r8(this, abstractC3097c);
        C2596r8 c2596r822 = c2596r8;
        Object obj2 = c2596r822.f9338p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2596r822.f9340r;
        if (i9 != 0) {
        }
        Media media2 = (Media) obj2;
        if (media2 == null) {
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
        }
        if (m7903z instanceof C0913l) {
        }
        num2 = (Integer) m7903z;
        return num2 == null ? null : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11582h(int i8, int i9, Integer num, AbstractC3097c abstractC3097c) {
        C2610s8 c2610s8;
        int i10;
        int i11;
        int i12;
        C2457h9 c2457h9;
        String str;
        if (abstractC3097c instanceof C2610s8) {
            c2610s8 = (C2610s8) abstractC3097c;
            int i13 = c2610s8.f9375t;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c2610s8.f9375t = i13 - Integer.MIN_VALUE;
                Object obj = c2610s8.f9373r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c2610s8.f9375t;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12221l1 c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    c2610s8.f9371p = i8;
                    c2610s8.f9372q = i9;
                    c2610s8.f9375t = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2272U0(c12221l1.f51588a, i8, i9, num, null), c2610s8);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    i11 = i8;
                    i12 = i9;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i12 = c2610s8.f9372q;
                    i11 = c2610s8.f9371p;
                    AbstractC4759u.m7881Y(obj);
                }
                c2457h9 = (C2457h9) obj;
                if (c2457h9 != null && (str = c2457h9.f8900b) != null) {
                    C0812O c0812o = C0812O.f2913a;
                    C0812O.m1866w(i11, str);
                }
                if (AbstractC5444k.m9023c(c2457h9 != null ? c2457h9.f8900b : null, "COMPLETED")) {
                    C0812O c0812o2 = C0812O.f2913a;
                    C0812O.m1852h(i11, c2457h9.f8899a);
                }
                AbstractC10303E.m16441E(AbstractC5147m.m8450u("AniList progress sync ", i11, c2457h9 != null ? "skipped" : "confirmed", " id=", " episode="), i12, C3057n0.f11008a);
                return C0900B.f3255a;
            }
        }
        c2610s8 = new C2610s8(this, abstractC3097c);
        Object obj2 = c2610s8.f9373r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c2610s8.f9375t;
        if (i10 != 0) {
        }
        c2457h9 = (C2457h9) obj2;
        if (c2457h9 != null) {
            C0812O c0812o3 = C0812O.f2913a;
            C0812O.m1866w(i11, str);
        }
        if (AbstractC5444k.m9023c(c2457h9 != null ? c2457h9.f8900b : null, "COMPLETED")) {
        }
        AbstractC10303E.m16441E(AbstractC5147m.m8450u("AniList progress sync ", i11, c2457h9 != null ? "skipped" : "confirmed", " id=", " episode="), i12, C3057n0.f11008a);
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11583i(int i8, int i9, Integer num, AbstractC3097c abstractC3097c) {
        C2624t8 c2624t8;
        int i10;
        InterfaceC2373b9 interfaceC2373b9;
        String str;
        if (abstractC3097c instanceof C2624t8) {
            c2624t8 = (C2624t8) abstractC3097c;
            int i11 = c2624t8.f9426t;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2624t8.f9426t = i11 - Integer.MIN_VALUE;
                Object obj = c2624t8.f9424r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c2624t8.f9426t;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12221l1 c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    c2624t8.f9422p = i8;
                    c2624t8.f9423q = i9;
                    c2624t8.f9426t = 1;
                    obj = c12221l1.m19413Q(i8, i9, num, c2624t8);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i9 = c2624t8.f9423q;
                    i8 = c2624t8.f9422p;
                    AbstractC4759u.m7881Y(obj);
                }
                interfaceC2373b9 = (InterfaceC2373b9) obj;
                if (!(interfaceC2373b9 instanceof C2359a9)) {
                    C2359a9 c2359a9 = (C2359a9) interfaceC2373b9;
                    String str2 = c2359a9.f8491f;
                    if (str2 != null) {
                        C0812O c0812o = C0812O.f2913a;
                        C0812O.m1866w(i8, str2);
                    }
                    if (AbstractC5444k.m9023c(c2359a9.f8491f, "COMPLETED")) {
                        C0812O c0812o2 = C0812O.f2913a;
                        C0812O.m1852h(i8, c2359a9.f8487b);
                    }
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    Object obj2 = c2359a9.f8489d;
                    str = obj2 != null ? obj2 : "none";
                    String str3 = c2359a9.f8492g;
                    if (str3 == null) {
                        str3 = "unchanged";
                    }
                    StringBuilder m16470x = AbstractC10303E.m16470x("MAL progress sync confirmed id=", i8, " malId=");
                    AbstractC5147m.m8424C(m16470x, c2359a9.f8488c, " target=", i9, " previous=");
                    m16470x.append(str);
                    m16470x.append(" confirmed=");
                    m16470x.append(c2359a9.f8490e);
                    m16470x.append(" status=");
                    m16470x.append(str3);
                    c3057n0.m5415e(m16470x.toString());
                } else {
                    if (!(interfaceC2373b9 instanceof C2345Z8)) {
                        throw new C0907f();
                    }
                    C3057n0 c3057n02 = C3057n0.f11008a;
                    C2345Z8 c2345z8 = (C2345Z8) interfaceC2373b9;
                    Object obj3 = c2345z8.f8446d;
                    if (obj3 == null) {
                        obj3 = "none";
                    }
                    Object obj4 = c2345z8.f8447e;
                    str = obj4 != null ? obj4 : "none";
                    String lowerCase = c2345z8.f8445c.name().toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    c3057n02.m5415e("MAL progress sync skipped id=" + i8 + " malId=" + obj3 + " target=" + i9 + " remote=" + str + " reason=" + lowerCase);
                }
                return C0900B.f3255a;
            }
        }
        c2624t8 = new C2624t8(this, abstractC3097c);
        Object obj5 = c2624t8.f9424r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c2624t8.f9426t;
        if (i10 != 0) {
        }
        interfaceC2373b9 = (InterfaceC2373b9) obj5;
        if (!(interfaceC2373b9 instanceof C2359a9)) {
        }
        return C0900B.f3255a;
    }
}
