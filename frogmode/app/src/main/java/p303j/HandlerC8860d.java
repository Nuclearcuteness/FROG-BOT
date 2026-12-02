package p303j;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p011B2.C0320d;
import p396t3.C11053Y0;
import p436y3.AbstractC12102n;
import p436y3.C12075J;
import p436y3.C12077L;
import p436y3.C12078M;
import p436y3.C12082Q;
import p436y3.C12097i;
import p436y3.C12098j;
import p436y3.C12100l;
import p436y3.C12112x;
import p436y3.InterfaceC12076K;
import p436y3.ServiceConnectionC12080O;

/* renamed from: j.d */
/* loaded from: classes3.dex */
public final class HandlerC8860d extends Handler {

    /* renamed from: a */
    public final /* synthetic */ int f37034a = 0;

    /* renamed from: b */
    public WeakReference f37035b;

    public /* synthetic */ HandlerC8860d() {
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C12100l c12100l;
        switch (this.f37034a) {
            case 0:
                int i8 = message.what;
                if (i8 != -3 && i8 != -2 && i8 != -1) {
                    if (i8 == 1) {
                        ((DialogInterface) message.obj).dismiss();
                        break;
                    }
                } else {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f37035b.get(), message.what);
                    break;
                }
                break;
            default:
                C12075J c12075j = (C12075J) this.f37035b.get();
                if (c12075j != null) {
                    int i9 = message.what;
                    int i10 = message.arg1;
                    int i11 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    SparseArray sparseArray = c12075j.f50947h;
                    ServiceConnectionC12080O serviceConnectionC12080O = c12075j.f50948i;
                    int i12 = 0;
                    InterfaceC12076K interfaceC12076K = null;
                    InterfaceC12076K interfaceC12076K2 = null;
                    ArrayList arrayList = serviceConnectionC12080O.f50972w;
                    switch (i9) {
                        case 0:
                            if (i10 == c12075j.f50946g) {
                                c12075j.f50946g = 0;
                                if (serviceConnectionC12080O.f50975z == c12075j) {
                                    serviceConnectionC12080O.m19283l();
                                }
                            }
                            if (((C12077L) sparseArray.get(i10)) != null) {
                                sparseArray.remove(i10);
                                C12077L.m19263a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (c12075j.f50945f == 0 && i10 == c12075j.f50946g && i11 >= 1) {
                                    c12075j.f50946g = 0;
                                    c12075j.f50945f = i11;
                                    C0320d m807e = C0320d.m807e(bundle);
                                    if (serviceConnectionC12080O.f50975z == c12075j) {
                                        serviceConnectionC12080O.m19327g(m807e);
                                    }
                                    if (serviceConnectionC12080O.f50975z == c12075j) {
                                        serviceConnectionC12080O.f50968A = true;
                                        int size = arrayList.size();
                                        while (i12 < size) {
                                            ((InterfaceC12076K) arrayList.get(i12)).mo19262c(serviceConnectionC12080O.f50975z);
                                            i12++;
                                        }
                                        C12098j c12098j = serviceConnectionC12080O.f51055q;
                                        if (c12098j != null) {
                                            C12075J c12075j2 = serviceConnectionC12080O.f50975z;
                                            int i13 = c12075j2.f50943d;
                                            c12075j2.f50943d = 1 + i13;
                                            c12075j2.m19257b(10, i13, 0, c12098j.f51034a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                C12077L c12077l = (C12077L) sparseArray.get(i10);
                                if (c12077l != null) {
                                    sparseArray.remove(i10);
                                    c12077l.m19264b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((C12077L) sparseArray.get(i10)) != null) {
                                    sparseArray.remove(i10);
                                    C12077L.m19263a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (c12075j.f50945f != 0) {
                                    C0320d m807e2 = C0320d.m807e(bundle4);
                                    if (serviceConnectionC12080O.f50975z == c12075j) {
                                        serviceConnectionC12080O.m19327g(m807e2);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 6:
                            if (!(obj instanceof Bundle)) {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            } else {
                                Bundle bundle5 = (Bundle) obj;
                                C12077L c12077l2 = (C12077L) sparseArray.get(i10);
                                if (bundle5 != null && bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i10);
                                    c12077l2.m19264b(bundle5);
                                    break;
                                } else {
                                    c12077l2.getClass();
                                    C12077L.m19263a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            }
                            break;
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (c12075j.f50945f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    C12097i c12097i = bundle7 != null ? new C12097i(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i14 = 0;
                                    while (i14 < size2) {
                                        Object obj2 = parcelableArrayList.get(i14);
                                        i14++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            c12100l = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            c12100l = new C12100l(bundle9 != null ? new C12097i(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(c12100l);
                                    }
                                    if (serviceConnectionC12080O.f50975z == c12075j) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i12 < size3) {
                                                Object obj3 = arrayList.get(i12);
                                                i12++;
                                                InterfaceC12076K interfaceC12076K3 = (InterfaceC12076K) obj3;
                                                if (interfaceC12076K3.mo19260a() == i11) {
                                                    interfaceC12076K2 = interfaceC12076K3;
                                                }
                                            }
                                        }
                                        if (interfaceC12076K2 instanceof C12078M) {
                                            ((C12078M) interfaceC12076K2).m19326l(c12097i, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (serviceConnectionC12080O.f50975z == c12075j) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i12 < size4) {
                                        Object obj4 = arrayList.get(i12);
                                        i12++;
                                        InterfaceC12076K interfaceC12076K4 = (InterfaceC12076K) obj4;
                                        if (interfaceC12076K4.mo19260a() == i11) {
                                            interfaceC12076K = interfaceC12076K4;
                                        }
                                    }
                                }
                                C11053Y0 c11053y0 = serviceConnectionC12080O.f50969B;
                                if (c11053y0 != null && (interfaceC12076K instanceof AbstractC12102n)) {
                                    AbstractC12102n abstractC12102n = (AbstractC12102n) interfaceC12076K;
                                    C12112x c12112x = ((C12082Q) c11053y0.f46982n).f50977b;
                                    if (c12112x.f51100u == abstractC12102n) {
                                        c12112x.m19345j(c12112x.m19338c(), 2);
                                    }
                                }
                                arrayList.remove(interfaceC12076K);
                                interfaceC12076K.mo19261b();
                                serviceConnectionC12080O.m19284m();
                                break;
                            }
                            break;
                    }
                    int i15 = ServiceConnectionC12080O.f50967C;
                    break;
                }
                break;
        }
    }

    public HandlerC8860d(C12075J c12075j) {
        this.f37035b = new WeakReference(c12075j);
    }
}
