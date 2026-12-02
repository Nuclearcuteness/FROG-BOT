package p174U3;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import p017C.C0422v;
import p047F3.C1079r;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p090K3.C1992i;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p116N3.AbstractC3169a;
import p166T3.AbstractC4512m;
import p166T3.AbstractC4519t;
import p166T3.AbstractC4520u;
import p166T3.C4486B;
import p166T3.C4491G;
import p166T3.C4500a;
import p166T3.C4508i;
import p166T3.C4516q;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p247c4.C6494c;
import p247c4.C6501j;
import p247c4.C6507p;
import p247c4.C6510s;
import p247c4.C6516y;
import p256d4.C6850q;
import p256d4.C6851r;
import p263e4.ExecutorC6943a;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7719z;
import p293h7.C7625A;
import p293h7.C7698o0;
import p293h7.InterfaceC7692l0;
import p442z0.AbstractC12295c;

/* renamed from: U3.J */
/* loaded from: classes.dex */
public final class C4737J {

    /* renamed from: a */
    public final C6510s f18740a;

    /* renamed from: b */
    public final Context f18741b;

    /* renamed from: c */
    public final String f18742c;

    /* renamed from: d */
    public final C6507p f18743d;

    /* renamed from: e */
    public final C4500a f18744e;

    /* renamed from: f */
    public final C4491G f18745f;

    /* renamed from: g */
    public final C4743e f18746g;

    /* renamed from: h */
    public final WorkDatabase f18747h;

    /* renamed from: i */
    public final C6516y f18748i;

    /* renamed from: j */
    public final C6494c f18749j;

    /* renamed from: k */
    public final ArrayList f18750k;

    /* renamed from: l */
    public final String f18751l;

    /* renamed from: m */
    public final C7698o0 f18752m;

    public C4737J(C4764z c4764z) {
        C6510s c6510s = c4764z.f18845e;
        this.f18740a = c6510s;
        this.f18741b = c4764z.f18847g;
        String str = c6510s.f26274a;
        this.f18742c = str;
        this.f18743d = c4764z.f18842b;
        C4500a c4500a = c4764z.f18841a;
        this.f18744e = c4500a;
        this.f18745f = c4500a.f17421d;
        this.f18746g = c4764z.f18843c;
        WorkDatabase workDatabase = c4764z.f18844d;
        this.f18747h = workDatabase;
        this.f18748i = workDatabase.mo10831v();
        this.f18749j = workDatabase.mo10816f();
        ArrayList arrayList = c4764z.f18846f;
        this.f18750k = arrayList;
        this.f18751l = AbstractC5147m.m8448s(AbstractC5147m.m8452w("Work [ id=", str, ", tags={ "), AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, null, 62), " } ]");
        this.f18752m = AbstractC7635F.m13222c();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m7825a(C4737J c4737j, AbstractC3097c abstractC3097c) {
        C4735H c4735h;
        int i8;
        Boolean bool;
        OverwritingInputMerger overwritingInputMerger;
        C4508i m7542a;
        char c6;
        char c8;
        final C4737J c4737j2 = c4737j;
        final int i9 = 0;
        try {
            if (abstractC3097c instanceof C4735H) {
                c4735h = (C4735H) abstractC3097c;
                int i10 = c4735h.f18735s;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c4735h.f18735s = i10 - Integer.MIN_VALUE;
                    Object obj = c4735h.f18733q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c4735h.f18735s;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C4500a c4500a = c4737j2.f18744e;
                        c4500a.f17430m.getClass();
                        boolean m9563D = AbstractC5779a.m9563D();
                        C6510s c6510s = c4737j2.f18740a;
                        String str = c6510s.f26297x;
                        String str2 = c6510s.f26276c;
                        if (m9563D && str != null) {
                            int hashCode = c6510s.hashCode();
                            if (Build.VERSION.SDK_INT >= 29) {
                                AbstractC3169a.m5547a(hashCode, AbstractC5779a.m9581Y(str));
                            } else {
                                String m9581Y = AbstractC5779a.m9581Y(str);
                                try {
                                    if (AbstractC5779a.f22893c == null) {
                                        c6 = 2;
                                        c8 = 1;
                                        try {
                                            AbstractC5779a.f22893c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                                        } catch (Exception e3) {
                                            e = e3;
                                            AbstractC5779a.m9562C("asyncTraceBegin", e);
                                            Callable callable = new Callable(c4737j2) { // from class: U3.y

                                                /* renamed from: b */
                                                public final /* synthetic */ C4737J f18840b;

                                                {
                                                    this.f18840b = c4737j2;
                                                }

                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    boolean z8;
                                                    switch (i9) {
                                                        case 0:
                                                            C4737J c4737j3 = this.f18840b;
                                                            C6510s c6510s2 = c4737j3.f18740a;
                                                            EnumC4493I enumC4493I = c6510s2.f26275b;
                                                            EnumC4493I enumC4493I2 = EnumC4493I.f17389m;
                                                            String str3 = c6510s2.f26276c;
                                                            if (enumC4493I != enumC4493I2) {
                                                                String str4 = AbstractC4738K.f18753a;
                                                                C4521v.m7575e().m7577a(str4, str3 + " is not in ENQUEUED state. Nothing more to do");
                                                                return Boolean.TRUE;
                                                            }
                                                            if (c6510s2.m11395d() || (c6510s2.f26275b == enumC4493I2 && c6510s2.f26284k > 0)) {
                                                                c4737j3.f18745f.getClass();
                                                                if (System.currentTimeMillis() < c6510s2.m11393a()) {
                                                                    C4521v.m7575e().m7577a(AbstractC4738K.f18753a, "Delaying execution for " + str3 + " because it is being executed before schedule.");
                                                                    return Boolean.TRUE;
                                                                }
                                                            }
                                                            return Boolean.FALSE;
                                                        default:
                                                            C4737J c4737j4 = this.f18840b;
                                                            C6516y c6516y = c4737j4.f18748i;
                                                            String str5 = c4737j4.f18742c;
                                                            if (c6516y.m11447i(str5) == EnumC4493I.f17389m) {
                                                                c6516y.m11454p(EnumC4493I.f17390n, str5);
                                                                WorkDatabase_Impl workDatabase_Impl = c6516y.f26307a;
                                                                workDatabase_Impl.m10812b();
                                                                C6501j c6501j = c6516y.f26316j;
                                                                C1992i m2170a = c6501j.m2170a();
                                                                z8 = true;
                                                                m2170a.mo2166h(1, str5);
                                                                try {
                                                                    workDatabase_Impl.m10813c();
                                                                    try {
                                                                        m2170a.m4152b();
                                                                        workDatabase_Impl.m10827q();
                                                                        c6501j.m2173d(m2170a);
                                                                        c6516y.m11455q(-256, str5);
                                                                    } finally {
                                                                        workDatabase_Impl.m10821k();
                                                                    }
                                                                } catch (Throwable th) {
                                                                    c6501j.m2173d(m2170a);
                                                                    throw th;
                                                                }
                                                            } else {
                                                                z8 = false;
                                                            }
                                                            return Boolean.valueOf(z8);
                                                    }
                                                }
                                            };
                                            WorkDatabase workDatabase = c4737j2.f18747h;
                                            bool = (Boolean) workDatabase.m10825o(callable);
                                            AbstractC5444k.m9027g(bool, "shouldExit");
                                            if (bool.booleanValue()) {
                                            }
                                        }
                                    } else {
                                        c6 = 2;
                                        c8 = 1;
                                    }
                                    Method method = AbstractC5779a.f22893c;
                                    Long valueOf = Long.valueOf(AbstractC5779a.f22891a);
                                    Integer valueOf2 = Integer.valueOf(hashCode);
                                    Object[] objArr = new Object[3];
                                    objArr[0] = valueOf;
                                    objArr[c8] = m9581Y;
                                    objArr[c6] = valueOf2;
                                    method.invoke(null, objArr);
                                } catch (Exception e8) {
                                    e = e8;
                                }
                                Callable callable2 = new Callable(c4737j2) { // from class: U3.y

                                    /* renamed from: b */
                                    public final /* synthetic */ C4737J f18840b;

                                    {
                                        this.f18840b = c4737j2;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        boolean z8;
                                        switch (i9) {
                                            case 0:
                                                C4737J c4737j3 = this.f18840b;
                                                C6510s c6510s2 = c4737j3.f18740a;
                                                EnumC4493I enumC4493I = c6510s2.f26275b;
                                                EnumC4493I enumC4493I2 = EnumC4493I.f17389m;
                                                String str3 = c6510s2.f26276c;
                                                if (enumC4493I != enumC4493I2) {
                                                    String str4 = AbstractC4738K.f18753a;
                                                    C4521v.m7575e().m7577a(str4, str3 + " is not in ENQUEUED state. Nothing more to do");
                                                    return Boolean.TRUE;
                                                }
                                                if (c6510s2.m11395d() || (c6510s2.f26275b == enumC4493I2 && c6510s2.f26284k > 0)) {
                                                    c4737j3.f18745f.getClass();
                                                    if (System.currentTimeMillis() < c6510s2.m11393a()) {
                                                        C4521v.m7575e().m7577a(AbstractC4738K.f18753a, "Delaying execution for " + str3 + " because it is being executed before schedule.");
                                                        return Boolean.TRUE;
                                                    }
                                                }
                                                return Boolean.FALSE;
                                            default:
                                                C4737J c4737j4 = this.f18840b;
                                                C6516y c6516y = c4737j4.f18748i;
                                                String str5 = c4737j4.f18742c;
                                                if (c6516y.m11447i(str5) == EnumC4493I.f17389m) {
                                                    c6516y.m11454p(EnumC4493I.f17390n, str5);
                                                    WorkDatabase_Impl workDatabase_Impl = c6516y.f26307a;
                                                    workDatabase_Impl.m10812b();
                                                    C6501j c6501j = c6516y.f26316j;
                                                    C1992i m2170a = c6501j.m2170a();
                                                    z8 = true;
                                                    m2170a.mo2166h(1, str5);
                                                    try {
                                                        workDatabase_Impl.m10813c();
                                                        try {
                                                            m2170a.m4152b();
                                                            workDatabase_Impl.m10827q();
                                                            c6501j.m2173d(m2170a);
                                                            c6516y.m11455q(-256, str5);
                                                        } finally {
                                                            workDatabase_Impl.m10821k();
                                                        }
                                                    } catch (Throwable th) {
                                                        c6501j.m2173d(m2170a);
                                                        throw th;
                                                    }
                                                } else {
                                                    z8 = false;
                                                }
                                                return Boolean.valueOf(z8);
                                        }
                                    }
                                };
                                WorkDatabase workDatabase2 = c4737j2.f18747h;
                                bool = (Boolean) workDatabase2.m10825o(callable2);
                                AbstractC5444k.m9027g(bool, "shouldExit");
                                if (bool.booleanValue()) {
                                    return new C4730C();
                                }
                                boolean m11395d = c6510s.m11395d();
                                String str3 = c4737j2.f18742c;
                                if (m11395d) {
                                    m7542a = c6510s.f26278e;
                                } else {
                                    c4500a.f17423f.getClass();
                                    String str4 = c6510s.f26277d;
                                    AbstractC5444k.m9028h(str4, "className");
                                    String str5 = AbstractC4512m.f17460a;
                                    try {
                                        Object newInstance = Class.forName(str4).getDeclaredConstructor(null).newInstance(null);
                                        AbstractC5444k.m9026f(newInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                                        overwritingInputMerger = (OverwritingInputMerger) newInstance;
                                    } catch (Exception e9) {
                                        C4521v.m7575e().m7580d(AbstractC4512m.f17460a, "Trouble instantiating ".concat(str4), e9);
                                        overwritingInputMerger = null;
                                    }
                                    if (overwritingInputMerger == null) {
                                        C4521v.m7575e().m7579c(AbstractC4738K.f18753a, "Could not create Input Merger ".concat(str4));
                                        return new C4728A();
                                    }
                                    List m7871M = AbstractC4759u.m7871M(c6510s.f26278e);
                                    C6516y c6516y = c4737j2.f18748i;
                                    c6516y.getClass();
                                    C1079r m2161c = C1079r.m2161c(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                                    m2161c.mo2166h(1, str3);
                                    WorkDatabase_Impl workDatabase_Impl = c6516y.f26307a;
                                    workDatabase_Impl.m10812b();
                                    Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
                                    try {
                                        ArrayList arrayList = new ArrayList(m19516K.getCount());
                                        while (m19516K.moveToNext()) {
                                            arrayList.add(C4508i.m7559a(m19516K.getBlob(0)));
                                        }
                                        m19516K.close();
                                        m2161c.m2167i();
                                        ArrayList m2317c1 = AbstractC1147p.m2317c1(m7871M, arrayList);
                                        C4486B c4486b = new C4486B();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        int size = m2317c1.size();
                                        while (i9 < size) {
                                            Object obj2 = m2317c1.get(i9);
                                            i9++;
                                            Map unmodifiableMap = Collections.unmodifiableMap(((C4508i) obj2).f17453a);
                                            AbstractC5444k.m9027g(unmodifiableMap, "unmodifiableMap(values)");
                                            linkedHashMap.putAll(unmodifiableMap);
                                            m2317c1 = m2317c1;
                                        }
                                        c4486b.m7544c(linkedHashMap);
                                        m7542a = c4486b.m7542a();
                                    } catch (Throwable th) {
                                        m19516K.close();
                                        m2161c.m2167i();
                                        throw th;
                                    }
                                }
                                UUID fromString = UUID.fromString(str3);
                                ArrayList arrayList2 = c4737j2.f18750k;
                                C6507p c6507p = c4737j2.f18743d;
                                C6851r c6851r = new C6851r(workDatabase2, c6507p);
                                C6850q c6850q = new C6850q(workDatabase2, c4737j2.f18746g, c6507p);
                                WorkerParameters workerParameters = new WorkerParameters();
                                workerParameters.f25389a = fromString;
                                workerParameters.f25390b = m7542a;
                                new HashSet(arrayList2);
                                workerParameters.f25391c = c6510s.f26284k;
                                workerParameters.f25392d = c4500a.f17418a;
                                workerParameters.f25393e = c4500a.f17419b;
                                workerParameters.f25394f = c6507p;
                                C4491G c4491g = c4500a.f17422e;
                                workerParameters.f25395g = c4491g;
                                workerParameters.f25396h = c6851r;
                                workerParameters.f25397i = c6850q;
                                try {
                                    AbstractC4520u m7547a = c4491g.m7547a(c4737j2.f18741b, str2, workerParameters);
                                    m7547a.f17475d = true;
                                    InterfaceC2723j interfaceC2723j = c4735h.f11112n;
                                    AbstractC5444k.m9025e(interfaceC2723j);
                                    InterfaceC2721h mo3363z = interfaceC2723j.mo3363z(C7625A.f31439n);
                                    AbstractC5444k.m9025e(mo3363z);
                                    InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) mo3363z;
                                    interfaceC7692l0.mo13205q(new C0422v(m7547a, m9563D, str, c4737j2));
                                    final int i11 = 1;
                                    Object m10825o = workDatabase2.m10825o(new Callable(c4737j2) { // from class: U3.y

                                        /* renamed from: b */
                                        public final /* synthetic */ C4737J f18840b;

                                        {
                                            this.f18840b = c4737j2;
                                        }

                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            boolean z8;
                                            switch (i11) {
                                                case 0:
                                                    C4737J c4737j3 = this.f18840b;
                                                    C6510s c6510s2 = c4737j3.f18740a;
                                                    EnumC4493I enumC4493I = c6510s2.f26275b;
                                                    EnumC4493I enumC4493I2 = EnumC4493I.f17389m;
                                                    String str32 = c6510s2.f26276c;
                                                    if (enumC4493I != enumC4493I2) {
                                                        String str42 = AbstractC4738K.f18753a;
                                                        C4521v.m7575e().m7577a(str42, str32 + " is not in ENQUEUED state. Nothing more to do");
                                                        return Boolean.TRUE;
                                                    }
                                                    if (c6510s2.m11395d() || (c6510s2.f26275b == enumC4493I2 && c6510s2.f26284k > 0)) {
                                                        c4737j3.f18745f.getClass();
                                                        if (System.currentTimeMillis() < c6510s2.m11393a()) {
                                                            C4521v.m7575e().m7577a(AbstractC4738K.f18753a, "Delaying execution for " + str32 + " because it is being executed before schedule.");
                                                            return Boolean.TRUE;
                                                        }
                                                    }
                                                    return Boolean.FALSE;
                                                default:
                                                    C4737J c4737j4 = this.f18840b;
                                                    C6516y c6516y2 = c4737j4.f18748i;
                                                    String str52 = c4737j4.f18742c;
                                                    if (c6516y2.m11447i(str52) == EnumC4493I.f17389m) {
                                                        c6516y2.m11454p(EnumC4493I.f17390n, str52);
                                                        WorkDatabase_Impl workDatabase_Impl2 = c6516y2.f26307a;
                                                        workDatabase_Impl2.m10812b();
                                                        C6501j c6501j = c6516y2.f26316j;
                                                        C1992i m2170a = c6501j.m2170a();
                                                        z8 = true;
                                                        m2170a.mo2166h(1, str52);
                                                        try {
                                                            workDatabase_Impl2.m10813c();
                                                            try {
                                                                m2170a.m4152b();
                                                                workDatabase_Impl2.m10827q();
                                                                c6501j.m2173d(m2170a);
                                                                c6516y2.m11455q(-256, str52);
                                                            } finally {
                                                                workDatabase_Impl2.m10821k();
                                                            }
                                                        } catch (Throwable th2) {
                                                            c6501j.m2173d(m2170a);
                                                            throw th2;
                                                        }
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    return Boolean.valueOf(z8);
                                            }
                                        }
                                    });
                                    AbstractC5444k.m9027g(m10825o, "workDatabase.runInTransa…e\n            }\n        )");
                                    if (!((Boolean) m10825o).booleanValue()) {
                                        return new C4730C();
                                    }
                                    if (interfaceC7692l0.isCancelled()) {
                                        return new C4730C();
                                    }
                                    ExecutorC6943a executorC6943a = (ExecutorC6943a) c6507p.f26252d;
                                    AbstractC5444k.m9027g(executorC6943a, "workTaskExecutor.getMainThreadExecutor()");
                                    AbstractC7719z m13235p = AbstractC7635F.m13235p(executorC6943a);
                                    C4736I c4736i = new C4736I(c4737j2, m7547a, c6850q, null);
                                    c4735h.f18732p = c4737j2;
                                    c4735h.f18735s = 1;
                                    obj = AbstractC7635F.m13216H(m13235p, c4736i, c4735h);
                                    if (obj == enumC2975a) {
                                        return enumC2975a;
                                    }
                                } catch (Throwable unused) {
                                    String str6 = AbstractC4738K.f18753a;
                                    C4521v.m7575e().m7579c(str6, "Could not create Worker " + str2);
                                    return new C4728A();
                                }
                            }
                        }
                        Callable callable22 = new Callable(c4737j2) { // from class: U3.y

                            /* renamed from: b */
                            public final /* synthetic */ C4737J f18840b;

                            {
                                this.f18840b = c4737j2;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                boolean z8;
                                switch (i9) {
                                    case 0:
                                        C4737J c4737j3 = this.f18840b;
                                        C6510s c6510s2 = c4737j3.f18740a;
                                        EnumC4493I enumC4493I = c6510s2.f26275b;
                                        EnumC4493I enumC4493I2 = EnumC4493I.f17389m;
                                        String str32 = c6510s2.f26276c;
                                        if (enumC4493I != enumC4493I2) {
                                            String str42 = AbstractC4738K.f18753a;
                                            C4521v.m7575e().m7577a(str42, str32 + " is not in ENQUEUED state. Nothing more to do");
                                            return Boolean.TRUE;
                                        }
                                        if (c6510s2.m11395d() || (c6510s2.f26275b == enumC4493I2 && c6510s2.f26284k > 0)) {
                                            c4737j3.f18745f.getClass();
                                            if (System.currentTimeMillis() < c6510s2.m11393a()) {
                                                C4521v.m7575e().m7577a(AbstractC4738K.f18753a, "Delaying execution for " + str32 + " because it is being executed before schedule.");
                                                return Boolean.TRUE;
                                            }
                                        }
                                        return Boolean.FALSE;
                                    default:
                                        C4737J c4737j4 = this.f18840b;
                                        C6516y c6516y2 = c4737j4.f18748i;
                                        String str52 = c4737j4.f18742c;
                                        if (c6516y2.m11447i(str52) == EnumC4493I.f17389m) {
                                            c6516y2.m11454p(EnumC4493I.f17390n, str52);
                                            WorkDatabase_Impl workDatabase_Impl2 = c6516y2.f26307a;
                                            workDatabase_Impl2.m10812b();
                                            C6501j c6501j = c6516y2.f26316j;
                                            C1992i m2170a = c6501j.m2170a();
                                            z8 = true;
                                            m2170a.mo2166h(1, str52);
                                            try {
                                                workDatabase_Impl2.m10813c();
                                                try {
                                                    m2170a.m4152b();
                                                    workDatabase_Impl2.m10827q();
                                                    c6501j.m2173d(m2170a);
                                                    c6516y2.m11455q(-256, str52);
                                                } finally {
                                                    workDatabase_Impl2.m10821k();
                                                }
                                            } catch (Throwable th2) {
                                                c6501j.m2173d(m2170a);
                                                throw th2;
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        return Boolean.valueOf(z8);
                                }
                            }
                        };
                        WorkDatabase workDatabase22 = c4737j2.f18747h;
                        bool = (Boolean) workDatabase22.m10825o(callable22);
                        AbstractC5444k.m9027g(bool, "shouldExit");
                        if (bool.booleanValue()) {
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4737j2 = c4735h.f18732p;
                        AbstractC4759u.m7881Y(obj);
                    }
                    AbstractC4519t abstractC4519t = (AbstractC4519t) obj;
                    AbstractC5444k.m9027g(abstractC4519t, "result");
                    return new C4729B(abstractC4519t);
                }
            }
            if (i8 != 0) {
            }
            AbstractC4519t abstractC4519t2 = (AbstractC4519t) obj;
            AbstractC5444k.m9027g(abstractC4519t2, "result");
            return new C4729B(abstractC4519t2);
        } catch (CancellationException e10) {
            String str7 = AbstractC4738K.f18753a;
            C4521v m7575e = C4521v.m7575e();
            String m8448s = AbstractC5147m.m8448s(new StringBuilder(), c4737j2.f18751l, " was cancelled");
            if (m7575e.f17478a <= 4) {
                Log.i(str7, m8448s, e10);
            }
            throw e10;
        } catch (Throwable th2) {
            C4521v.m7575e().m7580d(AbstractC4738K.f18753a, AbstractC5147m.m8448s(new StringBuilder(), c4737j2.f18751l, " failed because it threw an exception/error"), th2);
            return new C4728A();
        }
        c4735h = new C4735H(c4737j2, abstractC3097c);
        Object obj3 = c4735h.f18733q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c4735h.f18735s;
    }

    /* renamed from: b */
    public final void m7826b(int i8) {
        EnumC4493I enumC4493I = EnumC4493I.f17389m;
        C6516y c6516y = this.f18748i;
        String str = this.f18742c;
        c6516y.m11454p(enumC4493I, str);
        this.f18745f.getClass();
        c6516y.m11452n(System.currentTimeMillis(), str);
        c6516y.m11451m(this.f18740a.f26295v, str);
        c6516y.m11450l(-1L, str);
        c6516y.m11455q(i8, str);
    }

    /* renamed from: c */
    public final void m7827c() {
        this.f18745f.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C6516y c6516y = this.f18748i;
        String str = this.f18742c;
        c6516y.m11452n(currentTimeMillis, str);
        c6516y.m11454p(EnumC4493I.f17389m, str);
        WorkDatabase_Impl workDatabase_Impl = c6516y.f26307a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = c6516y.f26317k;
        C1992i m2170a = c6501j.m2170a();
        m2170a.mo2166h(1, str);
        try {
            workDatabase_Impl.m10813c();
            try {
                m2170a.m4152b();
                workDatabase_Impl.m10827q();
                c6501j.m2173d(m2170a);
                c6516y.m11451m(this.f18740a.f26295v, str);
                workDatabase_Impl.m10812b();
                C6501j c6501j2 = c6516y.f26313g;
                C1992i m2170a2 = c6501j2.m2170a();
                m2170a2.mo2166h(1, str);
                try {
                    workDatabase_Impl.m10813c();
                    try {
                        m2170a2.m4152b();
                        workDatabase_Impl.m10827q();
                        c6501j2.m2173d(m2170a2);
                        c6516y.m11450l(-1L, str);
                    } finally {
                    }
                } catch (Throwable th) {
                    c6501j2.m2173d(m2170a2);
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            c6501j.m2173d(m2170a);
            throw th2;
        }
    }

    /* renamed from: d */
    public final void m7828d(AbstractC4519t abstractC4519t) {
        AbstractC5444k.m9028h(abstractC4519t, "result");
        String str = this.f18742c;
        ArrayList m2348k0 = AbstractC1148q.m2348k0(str);
        while (true) {
            boolean isEmpty = m2348k0.isEmpty();
            C6516y c6516y = this.f18748i;
            if (isEmpty) {
                C4508i m7570b = ((C4516q) abstractC4519t).m7570b();
                AbstractC5444k.m9027g(m7570b, "failure.outputData");
                c6516y.m11451m(this.f18740a.f26295v, str);
                c6516y.m11453o(str, m7570b);
                return;
            }
            String str2 = (String) AbstractC1154w.m2359B0(m2348k0);
            if (c6516y.m11447i(str2) != EnumC4493I.f17394r) {
                c6516y.m11454p(EnumC4493I.f17392p, str2);
            }
            m2348k0.addAll(this.f18749j.m11327q(str2));
        }
    }
}
