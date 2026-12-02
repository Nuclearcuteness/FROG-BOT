package com.anilili.data.remote;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import p041E6.C0907f;
import p041E6.C0913l;
import p041E6.C0914m;
import p059G6.C1329g;
import p091K4.C2613sb;
import p091K4.C2627tb;
import p091K4.C2655vb;
import p091K4.C2669wb;
import p091K4.C2683xb;
import p091K4.C2697yb;
import p091K4.EnumC2641ub;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p153R7.AbstractC4002a;
import p166T3.C4516q;
import p166T3.C4517r;
import p166T3.C4518s;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11869z;
import p437y4.C12221l1;
import p446z4.C12414J;

/* loaded from: classes3.dex */
public final class SimklSyncWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimklSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "params");
    }

    /* renamed from: h */
    public static void m11584h(String str, int i8, String str2, String str3, String str4) {
        C3057n0 c3057n0 = C3057n0.f11008a;
        C1329g c1329g = new C1329g();
        c1329g.put("op", str2);
        c1329g.put("id", Integer.valueOf(i8));
        if (str3.length() > 0) {
            c1329g.put("value", str3);
        }
        c1329g.put("outcome", str);
        if (str4 != null) {
            c1329g.put("reason", str4);
        }
        C3057n0.m5402f(c3057n0, "simkl", "simkl.sync", c1329g.m2804c(), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10806d(InterfaceC2717d interfaceC2717d) {
        C2683xb c2683xb;
        int i8;
        int i9;
        Exception e3;
        String str;
        String str2;
        boolean z8;
        int i10;
        try {
            if (interfaceC2717d instanceof C2683xb) {
                c2683xb = (C2683xb) interfaceC2717d;
                int i11 = c2683xb.f9607u;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c2683xb.f9607u = i11 - Integer.MIN_VALUE;
                    Object obj = c2683xb.f9605s;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c2683xb.f9607u;
                    WorkerParameters workerParameters = this.f17473b;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        int m7560b = workerParameters.f25390b.m7560b(0, "anilist_id");
                        String m7561c = workerParameters.f25390b.m7561c("op");
                        if (m7561c == null) {
                            m7561c = "";
                        }
                        String m7561c2 = workerParameters.f25390b.m7561c("value");
                        String str3 = m7561c2 != null ? m7561c2 : "";
                        if (m7560b <= 0 || m7561c.length() == 0) {
                            return new C4516q();
                        }
                        C12414J c12414j = C12414J.f52388a;
                        if (!C12414J.m19656f()) {
                            m11584h("abandoned", m7560b, m7561c, str3, "signed_out");
                            return new C4518s();
                        }
                        try {
                            c2683xb.f9603q = m7561c;
                            c2683xb.f9604r = str3;
                            c2683xb.f9602p = m7560b;
                            c2683xb.f9607u = 1;
                            Object m11585g = m11585g(m7560b, c2683xb, m7561c, str3);
                            if (m11585g == obj2) {
                                return obj2;
                            }
                            i9 = m7560b;
                            obj = m11585g;
                            str = m7561c;
                            str2 = str3;
                        } catch (C2655vb unused) {
                            i9 = m7560b;
                            str = m7561c;
                            str2 = str3;
                            m11584h("abandoned", i9, str, str2, "signed_out");
                            return new C4518s();
                        } catch (Exception e8) {
                            i9 = m7560b;
                            e3 = e8;
                            str = m7561c;
                            str2 = str3;
                            C2627tb c2627tb = !(e3 instanceof C2627tb) ? (C2627tb) e3 : null;
                            z8 = c2627tb != null || (i10 = c2627tb.f9438m) == 429 || i10 >= 500;
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            StringBuilder m8450u = AbstractC5147m.m8450u("Simkl ", workerParameters.f25391c + 1, str, " attempt ", "/6 failed id=");
                            m8450u.append(i9);
                            c3057n0.m5419t(m8450u.toString(), e3);
                            if (!z8 && workerParameters.f25391c + 1 < 6) {
                                return new C4517r();
                            }
                            m11584h("exhausted", i9, str, str2, null);
                            return new C4518s();
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i9 = c2683xb.f9602p;
                        str2 = c2683xb.f9604r;
                        str = c2683xb.f9603q;
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (C2655vb unused2) {
                            m11584h("abandoned", i9, str, str2, "signed_out");
                            return new C4518s();
                        } catch (Exception e9) {
                            e3 = e9;
                            if (!(e3 instanceof C2627tb)) {
                            }
                            if (c2627tb != null) {
                            }
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            StringBuilder m8450u2 = AbstractC5147m.m8450u("Simkl ", workerParameters.f25391c + 1, str, " attempt ", "/6 failed id=");
                            m8450u2.append(i9);
                            c3057n02.m5419t(m8450u2.toString(), e3);
                            if (!z8) {
                            }
                            m11584h("exhausted", i9, str, str2, null);
                            return new C4518s();
                        }
                    }
                    m11584h((String) obj, i9, str, str2, null);
                    return new C4518s();
                }
            }
            if (i8 != 0) {
            }
            m11584h((String) obj, i9, str, str2, null);
            return new C4518s();
        } catch (CancellationException e10) {
            throw e10;
        }
        c2683xb = new C2683xb(this, (AbstractC3097c) interfaceC2717d);
        Object obj3 = c2683xb.f9605s;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2683xb.f9607u;
        WorkerParameters workerParameters2 = this.f17473b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0293, code lost:
    
        if (r5.equals("CURRENT") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x029f, code lost:
    
        if (r5.equals("PLANNING") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01de, code lost:
    
        if (r0 == r4) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0225, code lost:
    
        if (r0 == r4) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x028a, code lost:
    
        if (r5.equals("REPEATING") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0296, code lost:
    
        r15 = "watching";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x03a4 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Integer, java.lang.Number, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v44, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v47, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11585g(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C2669wb c2669wb;
        ?? r52;
        String str3;
        C12221l1 c12221l1;
        String str4;
        String str5;
        Object m7903z;
        Throwable m1988a;
        ?? r02;
        C11837A c11837a;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        C11869z c11869z;
        String str11;
        boolean booleanValue;
        C2697yb c2697yb;
        String str12;
        String str13;
        String str14;
        int i9 = i8;
        if (abstractC3097c instanceof C2669wb) {
            c2669wb = (C2669wb) abstractC3097c;
            int i10 = c2669wb.f9560v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2669wb.f9560v = i10 - Integer.MIN_VALUE;
                Object obj = c2669wb.f9558t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                r52 = c2669wb.f9560v;
                String str15 = "plantowatch";
                switch (r52) {
                    case 0:
                        AbstractC4759u.m7881Y(obj);
                        try {
                            c12221l1 = AbstractC10102f.f43269a;
                            try {
                            } catch (Throwable th) {
                                th = th;
                                m7903z = AbstractC4759u.m7903z(th);
                                String str16 = str3;
                                str4 = r52;
                                str5 = str16;
                                m1988a = C0914m.m1988a(m7903z);
                                if (m1988a == null) {
                                }
                                if (m7903z instanceof C0913l) {
                                }
                                r02 = (Integer) m7903z;
                                c11837a = new C11837A();
                                AbstractC10108l.m16138q0(c11837a, "anilist", Integer.valueOf(i9));
                                if (r02 != null) {
                                }
                                C11869z m19033a = c11837a.m19033a();
                                switch (str4.hashCode()) {
                                    case -1001078227:
                                        break;
                                    case -934610812:
                                        break;
                                    case -892481550:
                                        break;
                                    case 109211271:
                                        break;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r52 = str;
                        }
                        if (c12221l1 == null) {
                            AbstractC5444k.m9032l("repository");
                            throw null;
                        }
                        r52 = str;
                        try {
                            c2669wb.f9555q = r52;
                            c2669wb.f9556r = str2;
                            c2669wb.f9554p = i9;
                            c2669wb.f9560v = 1;
                            obj = c12221l1.m19449x(i9, c2669wb);
                        } catch (Throwable th3) {
                            th = th3;
                            str3 = str2;
                            m7903z = AbstractC4759u.m7903z(th);
                            String str162 = str3;
                            str4 = r52;
                            str5 = str162;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a == null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            r02 = (Integer) m7903z;
                            c11837a = new C11837A();
                            AbstractC10108l.m16138q0(c11837a, "anilist", Integer.valueOf(i9));
                            if (r02 != null) {
                            }
                            C11869z m19033a2 = c11837a.m19033a();
                            switch (str4.hashCode()) {
                                case -1001078227:
                                    break;
                                case -934610812:
                                    break;
                                case -892481550:
                                    break;
                                case 109211271:
                                    break;
                            }
                        }
                        if (obj != enumC2975a) {
                            str4 = r52;
                            str5 = str2;
                            m7903z = (Integer) obj;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a == null && (m1988a instanceof CancellationException)) {
                                throw m1988a;
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            r02 = (Integer) m7903z;
                            c11837a = new C11837A();
                            AbstractC10108l.m16138q0(c11837a, "anilist", Integer.valueOf(i9));
                            if (r02 != null && r02.intValue() > 0) {
                                AbstractC10108l.m16138q0(c11837a, "mal", r02);
                            }
                            C11869z m19033a22 = c11837a.m19033a();
                            switch (str4.hashCode()) {
                                case -1001078227:
                                    if (!str4.equals("progress")) {
                                        return "unknown";
                                    }
                                    C2613sb c2613sb = C2613sb.f9380a;
                                    int parseInt = Integer.parseInt(str5);
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    ArrayList arrayList = new ArrayList();
                                    int m6301E = AbstractC3487a.m6301E(parseInt, 0, 3000);
                                    int i11 = 1;
                                    if (1 <= m6301E) {
                                        while (true) {
                                            C11837A c11837a2 = new C11837A();
                                            AbstractC10108l.m16138q0(c11837a2, "number", Integer.valueOf(i11));
                                            arrayList.add(c11837a2.m19033a());
                                            if (i11 != m6301E) {
                                                i11++;
                                            }
                                        }
                                    }
                                    C11869z m7169k = AbstractC4002a.m7169k(new C11869z(linkedHashMap));
                                    c2669wb.f9555q = r02;
                                    c2669wb.f9556r = null;
                                    c2669wb.f9560v = 2;
                                    Object m4859g = c2613sb.m4859g(c2669wb, "/sync/history", m7169k);
                                    if (m4859g != enumC2975a) {
                                        str6 = r02;
                                        obj = m4859g;
                                        booleanValue = ((Boolean) obj).booleanValue();
                                        str13 = str6;
                                        if (booleanValue) {
                                            return "sent";
                                        }
                                        return "not_found mal=" + ((Object) (str13 != null ? str13 : "none"));
                                    }
                                    break;
                                case -934610812:
                                    if (!str4.equals("remove")) {
                                        return "unknown";
                                    }
                                    C2613sb c2613sb2 = C2613sb.f9380a;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    C11869z m7169k2 = AbstractC4002a.m7169k(new C11869z(linkedHashMap2));
                                    c2669wb.f9555q = r02;
                                    c2669wb.f9556r = null;
                                    c2669wb.f9560v = 5;
                                    Object m4859g2 = c2613sb2.m4859g(c2669wb, "/sync/history/remove", m7169k2);
                                    if (m4859g2 != enumC2975a) {
                                        str7 = r02;
                                        obj = m4859g2;
                                        booleanValue = ((Boolean) obj).booleanValue();
                                        str13 = str7;
                                        if (booleanValue) {
                                        }
                                    }
                                    break;
                                case -892481550:
                                    if (!str4.equals("status")) {
                                        return "unknown";
                                    }
                                    if (AbstractC5444k.m9023c(str5, "COMPLETED")) {
                                        C2613sb c2613sb3 = C2613sb.f9380a;
                                        C11837A c11837a3 = new C11837A();
                                        c11837a3.m19034b("ids", m19033a22);
                                        AbstractC10108l.m16139r0(c11837a3, "status", "completed");
                                        C11869z m7169k3 = AbstractC4002a.m7169k(c11837a3.m19033a());
                                        c2669wb.f9555q = r02;
                                        c2669wb.f9556r = null;
                                        c2669wb.f9560v = 3;
                                        Object m4859g3 = c2613sb3.m4859g(c2669wb, "/sync/history", m7169k3);
                                        if (m4859g3 != enumC2975a) {
                                            str9 = r02;
                                            obj = m4859g3;
                                            booleanValue = ((Boolean) obj).booleanValue();
                                            str13 = str9;
                                            if (booleanValue) {
                                            }
                                        }
                                    } else {
                                        AbstractC5444k.m9028h(str5, "aniListStatus");
                                        switch (str5.hashCode()) {
                                            case -1941992146:
                                                if (str5.equals("PAUSED")) {
                                                    str15 = "hold";
                                                    break;
                                                }
                                                str15 = null;
                                                break;
                                            case -1651248224:
                                                if (str5.equals("DROPPED")) {
                                                    str15 = "dropped";
                                                    break;
                                                }
                                                str15 = null;
                                                break;
                                            case -1642965155:
                                                break;
                                            case 1844922713:
                                                break;
                                            case 2131284039:
                                                break;
                                            default:
                                                str15 = null;
                                                break;
                                        }
                                        if (str15 == null) {
                                            return "skipped";
                                        }
                                        C2613sb c2613sb4 = C2613sb.f9380a;
                                        C11837A c11837a4 = new C11837A();
                                        c11837a4.m19034b("ids", m19033a22);
                                        AbstractC10108l.m16139r0(c11837a4, "to", str15);
                                        C11869z m7169k4 = AbstractC4002a.m7169k(c11837a4.m19033a());
                                        c2669wb.f9555q = r02;
                                        c2669wb.f9556r = null;
                                        c2669wb.f9560v = 4;
                                        Object m4859g4 = c2613sb4.m4859g(c2669wb, "/sync/add-to-list", m7169k4);
                                        if (m4859g4 != enumC2975a) {
                                            str8 = r02;
                                            obj = m4859g4;
                                            booleanValue = ((Boolean) obj).booleanValue();
                                            str13 = str8;
                                            if (booleanValue) {
                                            }
                                        }
                                    }
                                    break;
                                case 109211271:
                                    if (!str4.equals("saved")) {
                                        return "unknown";
                                    }
                                    C2613sb c2613sb5 = C2613sb.f9380a;
                                    ArrayList arrayList2 = new ArrayList();
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    arrayList2.add(new C11869z(linkedHashMap3));
                                    C11849f c11849f = new C11849f(arrayList2);
                                    c2669wb.f9555q = str5;
                                    c2669wb.f9556r = r02;
                                    c2669wb.f9557s = m19033a22;
                                    c2669wb.f9560v = 6;
                                    Object m4858f = c2613sb5.m4858f(c11849f, c2669wb);
                                    if (m4858f != enumC2975a) {
                                        str10 = str5;
                                        c11869z = m19033a22;
                                        str11 = r02;
                                        obj = m4858f;
                                        c2697yb = (C2697yb) obj;
                                        if (!c2697yb.f9641a) {
                                            boolean parseBoolean = Boolean.parseBoolean(str10);
                                            String str17 = c2697yb.f9642b;
                                            boolean z8 = c2697yb.f9643c;
                                            int ordinal = ((parseBoolean && str17 == null && !z8) ? EnumC2641ub.f9472m : (parseBoolean || !AbstractC5444k.m9023c(str17, "plantowatch") || z8) ? EnumC2641ub.f9474o : EnumC2641ub.f9473n).ordinal();
                                            if (ordinal == 0) {
                                                C2613sb c2613sb6 = C2613sb.f9380a;
                                                AbstractC5444k.m9028h(c11869z, "ids");
                                                C11837A c11837a5 = new C11837A();
                                                c11837a5.m19034b("ids", c11869z);
                                                AbstractC10108l.m16139r0(c11837a5, "to", "plantowatch");
                                                C11869z m19033a3 = c11837a5.m19033a();
                                                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                                C11869z c11869z2 = new C11869z(linkedHashMap4);
                                                c2669wb.f9555q = str11;
                                                c2669wb.f9556r = null;
                                                c2669wb.f9557s = null;
                                                c2669wb.f9560v = 7;
                                                obj = c2613sb6.m4859g(c2669wb, "/sync/add-to-list", c11869z2);
                                                str12 = str11;
                                                break;
                                            } else if (ordinal == 1) {
                                                C2613sb c2613sb7 = C2613sb.f9380a;
                                                AbstractC5444k.m9028h(c11869z, "ids");
                                                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                                C11869z c11869z3 = new C11869z(linkedHashMap5);
                                                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                                C11869z c11869z4 = new C11869z(linkedHashMap6);
                                                c2669wb.f9555q = str11;
                                                c2669wb.f9556r = null;
                                                c2669wb.f9557s = null;
                                                c2669wb.f9560v = 8;
                                                obj = c2613sb7.m4859g(c2669wb, "/sync/history/remove", c11869z4);
                                                str14 = str11;
                                                break;
                                            } else {
                                                if (ordinal == 2) {
                                                    return "kept list=".concat(str17 != null ? str17 : "none");
                                                }
                                                throw new C0907f();
                                            }
                                        } else {
                                            booleanValue = false;
                                            str13 = str11;
                                            if (booleanValue) {
                                            }
                                        }
                                    }
                                    break;
                                default:
                                    return "unknown";
                            }
                        }
                        return enumC2975a;
                    case 1:
                        i9 = c2669wb.f9554p;
                        str5 = (String) c2669wb.f9556r;
                        str4 = (String) c2669wb.f9555q;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            m7903z = (Integer) obj;
                        } catch (Throwable th4) {
                            th = th4;
                            String str18 = str4;
                            str3 = str5;
                            r52 = str18;
                            m7903z = AbstractC4759u.m7903z(th);
                            String str1622 = str3;
                            str4 = r52;
                            str5 = str1622;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a == null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            r02 = (Integer) m7903z;
                            c11837a = new C11837A();
                            AbstractC10108l.m16138q0(c11837a, "anilist", Integer.valueOf(i9));
                            if (r02 != null) {
                            }
                            C11869z m19033a222 = c11837a.m19033a();
                            switch (str4.hashCode()) {
                                case -1001078227:
                                    break;
                                case -934610812:
                                    break;
                                case -892481550:
                                    break;
                                case 109211271:
                                    break;
                            }
                        }
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                            break;
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        r02 = (Integer) m7903z;
                        c11837a = new C11837A();
                        AbstractC10108l.m16138q0(c11837a, "anilist", Integer.valueOf(i9));
                        if (r02 != null) {
                            AbstractC10108l.m16138q0(c11837a, "mal", r02);
                            break;
                        }
                        C11869z m19033a2222 = c11837a.m19033a();
                        switch (str4.hashCode()) {
                            case -1001078227:
                                break;
                            case -934610812:
                                break;
                            case -892481550:
                                break;
                            case 109211271:
                                break;
                        }
                    case 2:
                        ?? r12 = (Integer) c2669wb.f9555q;
                        AbstractC4759u.m7881Y(obj);
                        str6 = r12;
                        booleanValue = ((Boolean) obj).booleanValue();
                        str13 = str6;
                        if (booleanValue) {
                        }
                        break;
                    case 3:
                        ?? r13 = (Integer) c2669wb.f9555q;
                        AbstractC4759u.m7881Y(obj);
                        str9 = r13;
                        booleanValue = ((Boolean) obj).booleanValue();
                        str13 = str9;
                        if (booleanValue) {
                        }
                        break;
                    case 4:
                        ?? r14 = (Integer) c2669wb.f9555q;
                        AbstractC4759u.m7881Y(obj);
                        str8 = r14;
                        booleanValue = ((Boolean) obj).booleanValue();
                        str13 = str8;
                        if (booleanValue) {
                        }
                        break;
                    case 5:
                        ?? r15 = (Integer) c2669wb.f9555q;
                        AbstractC4759u.m7881Y(obj);
                        str7 = r15;
                        booleanValue = ((Boolean) obj).booleanValue();
                        str13 = str7;
                        if (booleanValue) {
                        }
                        break;
                    case 6:
                        C11869z c11869z5 = c2669wb.f9557s;
                        ?? r53 = (Integer) c2669wb.f9556r;
                        str10 = (String) c2669wb.f9555q;
                        AbstractC4759u.m7881Y(obj);
                        c11869z = c11869z5;
                        str11 = r53;
                        c2697yb = (C2697yb) obj;
                        if (!c2697yb.f9641a) {
                        }
                        break;
                    case 7:
                        ?? r16 = (Integer) c2669wb.f9555q;
                        AbstractC4759u.m7881Y(obj);
                        str12 = r16;
                        booleanValue = ((Boolean) obj).booleanValue();
                        str13 = str12;
                        if (booleanValue) {
                        }
                        break;
                    case 8:
                        ?? r17 = (Integer) c2669wb.f9555q;
                        AbstractC4759u.m7881Y(obj);
                        str14 = r17;
                        booleanValue = ((Boolean) obj).booleanValue();
                        str13 = str14;
                        if (booleanValue) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c2669wb = new C2669wb(this, abstractC3097c);
        Object obj2 = c2669wb.f9558t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        r52 = c2669wb.f9560v;
        String str152 = "plantowatch";
        switch (r52) {
        }
    }
}
