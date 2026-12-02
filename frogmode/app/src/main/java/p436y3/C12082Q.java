package p436y3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import p037E2.RunnableC0732n;
import p199X1.C5640w;
import p396t3.C11053Y0;

/* renamed from: y3.Q */
/* loaded from: classes3.dex */
public final class C12082Q {

    /* renamed from: a */
    public final Context f50976a;

    /* renamed from: b */
    public final C12112x f50977b;

    /* renamed from: d */
    public final PackageManager f50979d;

    /* renamed from: f */
    public boolean f50981f;

    /* renamed from: e */
    public final ArrayList f50980e = new ArrayList();

    /* renamed from: g */
    public final C5640w f50982g = new C5640w(5, this);

    /* renamed from: h */
    public final RunnableC0732n f50983h = new RunnableC0732n(23, this);

    /* renamed from: c */
    public final Handler f50978c = new Handler();

    public C12082Q(Context context, C12112x c12112x) {
        this.f50976a = context;
        this.f50977b = c12112x;
        this.f50979d = context.getPackageManager();
    }

    /* renamed from: a */
    public final void m19286a() {
        ArrayList arrayList;
        C12112x c12112x;
        int i8;
        if (this.f50981f) {
            ArrayList arrayList2 = new ArrayList();
            int i9 = Build.VERSION.SDK_INT;
            PackageManager packageManager = this.f50979d;
            if (i9 >= 30) {
                Intent intent = new Intent("android.media.MediaRoute2ProviderService");
                ArrayList arrayList3 = new ArrayList();
                Iterator<ResolveInfo> it = packageManager.queryIntentServices(intent, 0).iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().serviceInfo);
                }
                arrayList2 = arrayList3;
            }
            Iterator<ResolveInfo> it2 = packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            int i10 = 0;
            while (true) {
                boolean hasNext = it2.hasNext();
                arrayList = this.f50980e;
                boolean z8 = true;
                c12112x = this.f50977b;
                if (!hasNext) {
                    break;
                }
                ServiceInfo serviceInfo = it2.next().serviceInfo;
                if (serviceInfo != null) {
                    if ((C12068C.f50929c == null ? false : C12068C.m19244c().m19341f()) && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            ServiceInfo serviceInfo2 = (ServiceInfo) obj;
                            if (!serviceInfo.packageName.equals(serviceInfo2.packageName) || !serviceInfo.name.equals(serviceInfo2.name)) {
                            }
                        }
                    }
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    int size2 = arrayList.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            i12 = -1;
                            break;
                        }
                        ComponentName componentName = ((ServiceConnectionC12080O) arrayList.get(i12)).f50970u;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    if (i12 < 0) {
                        ServiceConnectionC12080O serviceConnectionC12080O = new ServiceConnectionC12080O(this.f50976a, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        serviceConnectionC12080O.f50969B = new C11053Y0(this, serviceConnectionC12080O);
                        if (!serviceConnectionC12080O.f50973x) {
                            serviceConnectionC12080O.f50973x = true;
                            serviceConnectionC12080O.m19284m();
                        }
                        i8 = i10 + 1;
                        arrayList.add(i10, serviceConnectionC12080O);
                        c12112x.m19336a(serviceConnectionC12080O, false);
                    } else if (i12 >= i10) {
                        ServiceConnectionC12080O serviceConnectionC12080O2 = (ServiceConnectionC12080O) arrayList.get(i12);
                        if (!serviceConnectionC12080O2.f50973x) {
                            serviceConnectionC12080O2.f50973x = true;
                            serviceConnectionC12080O2.m19284m();
                        }
                        if (serviceConnectionC12080O2.f50975z == null) {
                            if (!serviceConnectionC12080O2.f50973x || (serviceConnectionC12080O2.f51055q == null && serviceConnectionC12080O2.f50972w.isEmpty())) {
                                z8 = false;
                            }
                            if (z8) {
                                serviceConnectionC12080O2.m19283l();
                                serviceConnectionC12080O2.m19280i();
                            }
                        }
                        i8 = i10 + 1;
                        Collections.swap(arrayList, i12, i10);
                    }
                    i10 = i8;
                }
            }
            if (i10 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i10; size3--) {
                    ServiceConnectionC12080O serviceConnectionC12080O3 = (ServiceConnectionC12080O) arrayList.get(size3);
                    c12112x.m19344i(serviceConnectionC12080O3);
                    arrayList.remove(serviceConnectionC12080O3);
                    serviceConnectionC12080O3.f50969B = null;
                    if (serviceConnectionC12080O3.f50973x) {
                        serviceConnectionC12080O3.f50973x = false;
                        serviceConnectionC12080O3.m19284m();
                    }
                }
            }
        }
    }
}
