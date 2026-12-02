package p256d4;

import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import p004A3.C0137k;
import p026D.C0505m;
import p047F3.ExecutorC1083v;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p129P.AbstractC3489c;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p287h1.C7537k;

/* renamed from: d4.i */
/* loaded from: classes3.dex */
public abstract class AbstractC6842i {

    /* renamed from: a */
    public static final int[] f27383a = {13, 15, 14};

    /* renamed from: a */
    public static final void m12159a(int i8, StringBuilder sb) {
        if (i8 <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList.add("?");
        }
        sb.append(AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, null, 62));
    }

    /* renamed from: b */
    public static C6841h m12160b(int[] iArr, int[] iArr2) {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i8 : iArr) {
            try {
                builder.addCapability(i8);
            } catch (IllegalArgumentException e3) {
                C4521v m7575e = C4521v.m7575e();
                String str = C6841h.f27381b;
                String str2 = C6841h.f27381b;
                String str3 = "Ignoring adding capability '" + i8 + '\'';
                if (m7575e.f17478a <= 5) {
                    Log.w(str2, str3, e3);
                }
            }
        }
        int[] iArr3 = f27383a;
        for (int i9 = 0; i9 < 3; i9++) {
            int i10 = iArr3[i9];
            if (!AbstractC1145n.m2261U(iArr, i10)) {
                try {
                    builder.removeCapability(i10);
                } catch (IllegalArgumentException e8) {
                    C4521v m7575e2 = C4521v.m7575e();
                    String str4 = C6841h.f27381b;
                    String str5 = C6841h.f27381b;
                    String str6 = "Ignoring removing default capability '" + i10 + '\'';
                    if (m7575e2.f17478a <= 5) {
                        Log.w(str5, str6, e8);
                    }
                }
            }
        }
        for (int i11 : iArr2) {
            builder.addTransportType(i11);
        }
        NetworkRequest build = builder.build();
        AbstractC5444k.m9027g(build, "networkRequest.build()");
        return new C6841h(build);
    }

    /* renamed from: c */
    public static final C7537k m12161c(WorkDatabase workDatabase, C6507p c6507p, String str) {
        AbstractC5444k.m9028h(workDatabase, "<this>");
        AbstractC5444k.m9028h(c6507p, "executor");
        AbstractC5444k.m9028h(str, "name");
        C0505m c0505m = new C0505m(str, 7);
        ExecutorC1083v executorC1083v = (ExecutorC1083v) c6507p.f26249a;
        AbstractC5444k.m9027g(executorC1083v, "executor.serialTaskExecutor");
        return AbstractC3489c.m6436P(executorC1083v, "loadStatusFuture", new C0137k(c0505m, workDatabase));
    }

    /* renamed from: d */
    public static final int[] m12162d(NetworkRequest networkRequest) {
        boolean hasCapability;
        int[] capabilities;
        AbstractC5444k.m9028h(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            capabilities = networkRequest.getCapabilities();
            AbstractC5444k.m9027g(capabilities, "request.capabilities");
            return capabilities;
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < 30; i8++) {
            int i9 = iArr[i8];
            hasCapability = networkRequest.hasCapability(i9);
            if (hasCapability) {
                arrayList.add(Integer.valueOf(i9));
            }
        }
        return AbstractC1147p.m2331q1(arrayList);
    }

    /* renamed from: e */
    public static final int[] m12163e(NetworkRequest networkRequest) {
        boolean hasTransport;
        int[] transportTypes;
        AbstractC5444k.m9028h(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            transportTypes = networkRequest.getTransportTypes();
            AbstractC5444k.m9027g(transportTypes, "request.transportTypes");
            return transportTypes;
        }
        int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < 10; i8++) {
            int i9 = iArr[i8];
            hasTransport = networkRequest.hasTransport(i9);
            if (hasTransport) {
                arrayList.add(Integer.valueOf(i9));
            }
        }
        return AbstractC1147p.m2331q1(arrayList);
    }
}
