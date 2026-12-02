package p436y3;

import android.os.Handler;
import android.os.Message;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p386s1.C10872b;

/* renamed from: y3.u */
/* loaded from: classes3.dex */
public final class HandlerC12109u extends Handler {

    /* renamed from: a */
    public final ArrayList f51068a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f51069b = new ArrayList();

    /* renamed from: c */
    public final /* synthetic */ C12112x f51070c;

    public HandlerC12109u(C12112x c12112x) {
        this.f51070c = c12112x;
    }

    /* renamed from: a */
    public static void m19334a(C12106r c12106r, int i8, Object obj, int i9) {
        boolean z8;
        C12068C c12068c = c12106r.f51062a;
        int i10 = 65280 & i8;
        AbstractC12105q abstractC12105q = c12106r.f51063b;
        if (i10 != 256) {
            if (i10 != 512) {
                if (i10 == 768 && i8 == 769) {
                    abstractC12105q.mo10627l((C12073H) obj);
                }
                return;
            }
            switch (i8) {
                case Secp256k1CFunctions.SECP256K1_CONTEXT_SIGN /* 513 */:
                    abstractC12105q.mo10618a();
                    break;
                case 514:
                    abstractC12105q.mo10620c();
                    break;
                case 515:
                    abstractC12105q.mo10619b();
                    break;
            }
        }
        C12066A c12066a = (i8 == 264 || i8 == 262) ? (C12066A) ((C10872b) obj).f46269b : (C12066A) obj;
        C12066A c12066a2 = (i8 == 264 || i8 == 262) ? (C12066A) ((C10872b) obj).f46268a : null;
        if (c12066a != null) {
            boolean z9 = true;
            if ((c12106r.f51065d & 2) == 0 && !c12066a.m19231h(c12106r.f51064c)) {
                C12112x m19244c = C12068C.m19244c();
                if (m19244c != null) {
                    C12073H c12073h = m19244c.f51096q;
                    if (c12073h == null ? false : c12073h.f50936c) {
                        z8 = true;
                        z9 = (!z8 && c12066a.m19227d() && i8 == 262 && i9 == 3 && c12066a2 != null) ? true ^ c12066a2.m19227d() : false;
                    }
                }
                z8 = false;
                if (!z8) {
                }
            }
            if (z9) {
                switch (i8) {
                    case Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY /* 257 */:
                        abstractC12105q.mo10621d(c12068c, c12066a);
                        break;
                    case Secp256k1CFunctions.SECP256K1_EC_COMPRESSED /* 258 */:
                        abstractC12105q.mo10623f(c12068c, c12066a);
                        break;
                    case 259:
                        abstractC12105q.mo10622e(c12068c, c12066a);
                        break;
                    case 260:
                        abstractC12105q.mo10626k(c12066a);
                        break;
                    case 261:
                        abstractC12105q.getClass();
                        break;
                    case 262:
                        abstractC12105q.mo12000h(c12068c, c12066a, i9);
                        break;
                    case 263:
                        abstractC12105q.mo12001j(c12068c, c12066a, i9);
                        break;
                    case 264:
                        abstractC12105q.mo12000h(c12068c, c12066a, i9);
                        break;
                }
            }
        }
    }

    /* renamed from: b */
    public final void m19335b(int i8, Object obj) {
        obtainMessage(i8, obj).sendToTarget();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int m19292l;
        ArrayList arrayList = this.f51068a;
        int i8 = message.what;
        Object obj = message.obj;
        int i9 = message.arg1;
        C12112x c12112x = this.f51070c;
        if (i8 == 259 && c12112x.m19340e().f50909c.equals(((C12066A) obj).f50909c)) {
            c12112x.m19351p(true);
        }
        ArrayList arrayList2 = this.f51069b;
        if (i8 == 262) {
            C12066A c12066a = (C12066A) ((C10872b) obj).f46269b;
            c12112x.f51082c.m19298t(c12066a);
            if (c12112x.f51097r != null && c12066a.m19227d()) {
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    c12112x.f51082c.m19297s((C12066A) obj2);
                }
                arrayList2.clear();
            }
        } else if (i8 != 264) {
            switch (i8) {
                case Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY /* 257 */:
                    c12112x.f51082c.m19296r((C12066A) obj);
                    break;
                case Secp256k1CFunctions.SECP256K1_EC_COMPRESSED /* 258 */:
                    c12112x.f51082c.m19297s((C12066A) obj);
                    break;
                case 259:
                    C12087W c12087w = c12112x.f51082c;
                    C12066A c12066a2 = (C12066A) obj;
                    c12087w.getClass();
                    if (c12066a2.m19226c() != c12087w && (m19292l = c12087w.m19292l(c12066a2)) >= 0) {
                        c12087w.m19303y((C12086V) c12087w.f50995D.get(m19292l));
                        break;
                    }
                    break;
            }
        } else {
            C12066A c12066a3 = (C12066A) ((C10872b) obj).f46269b;
            arrayList2.add(c12066a3);
            c12112x.f51082c.m19296r(c12066a3);
            c12112x.f51082c.m19298t(c12066a3);
        }
        try {
            int size2 = c12112x.f51086g.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    int size3 = arrayList.size();
                    for (int i11 = 0; i11 < size3; i11++) {
                        m19334a((C12106r) arrayList.get(i11), i8, obj, i9);
                    }
                    arrayList.clear();
                    return;
                }
                ArrayList arrayList3 = c12112x.f51086g;
                C12068C c12068c = (C12068C) ((WeakReference) arrayList3.get(size2)).get();
                if (c12068c == null) {
                    arrayList3.remove(size2);
                } else {
                    arrayList.addAll(c12068c.f50931b);
                }
            }
        } catch (Throwable th) {
            arrayList.clear();
            throw th;
        }
    }
}
