package android.support.v4.media.session;

import android.media.MediaCodec;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.mediarouter.app.DialogC6234A;
import androidx.mediarouter.app.DialogC6247N;
import androidx.mediarouter.app.DialogC6255e;
import com.google.android.gms.internal.cast.RunnableC6729o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.C10375b;
import p003A2.C0064d0;
import p011B2.C0320d;
import p129P.AbstractC3489c;
import p138Q1.C3646a;
import p199X1.AbstractC5617G;
import p242c.C6442d;
import p288h2.C7541b;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p320k5.C9091K6;
import p335m2.C10121b;
import p335m2.C10126g;
import p339m6.RunnableC10201z;
import p379r2.C10752d;
import p379r2.C10753e;
import p396t3.C11114t0;
import p396t3.InterfaceC11111s0;
import p403u3.AbstractServiceC11307z;
import p403u3.C11266L;
import p403u3.C11272S;
import p403u3.C11274U;
import p403u3.C11295n;
import p403u3.RunnableC11304w;
import p403u3.RunnableC11305x;
import p403u3.RunnableC11306y;
import p436y3.AbstractC12103o;
import p436y3.C12077L;
import p436y3.C12090b;
import p436y3.C12108t;
import p436y3.C12112x;
import p436y3.C12114z;

/* renamed from: android.support.v4.media.session.q */
/* loaded from: classes3.dex */
public final class HandlerC6053q extends Handler {

    /* renamed from: a */
    public final /* synthetic */ int f24096a;

    /* renamed from: b */
    public Object f24097b;

    public /* synthetic */ HandlerC6053q() {
        this.f24096a = 8;
    }

    /* renamed from: a */
    private final void m10012a(Message message) {
        C10753e c10753e = (C10753e) this.f24097b;
        c10753e.getClass();
        int i8 = message.what;
        C10752d c10752d = null;
        if (i8 == 1) {
            C10752d c10752d2 = (C10752d) message.obj;
            try {
                c10753e.f45726a.queueInputBuffer(c10752d2.f45719a, 0, c10752d2.f45720b, c10752d2.f45722d, c10752d2.f45723e);
            } catch (RuntimeException e3) {
                AtomicReference atomicReference = c10753e.f45729d;
                while (!atomicReference.compareAndSet(null, e3) && atomicReference.get() == null) {
                }
            }
            c10752d = c10752d2;
        } else if (i8 == 2) {
            C10752d c10752d3 = (C10752d) message.obj;
            int i9 = c10752d3.f45719a;
            MediaCodec.CryptoInfo cryptoInfo = c10752d3.f45721c;
            long j8 = c10752d3.f45722d;
            int i10 = c10752d3.f45723e;
            try {
                synchronized (C10753e.f45725h) {
                    c10753e.f45726a.queueSecureInputBuffer(i9, 0, cryptoInfo, j8, i10);
                }
            } catch (RuntimeException e8) {
                AtomicReference atomicReference2 = c10753e.f45729d;
                while (!atomicReference2.compareAndSet(null, e8) && atomicReference2.get() == null) {
                }
            }
            c10752d = c10752d3;
        } else if (i8 == 3) {
            c10753e.f45730e.m9377g();
        } else if (i8 != 4) {
            AtomicReference atomicReference3 = c10753e.f45729d;
            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
            while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
            }
        } else {
            try {
                c10753e.f45726a.setParameters((Bundle) message.obj);
            } catch (RuntimeException e9) {
                AtomicReference atomicReference4 = c10753e.f45729d;
                while (!atomicReference4.compareAndSet(null, e9) && atomicReference4.get() == null) {
                }
            }
        }
        if (c10752d != null) {
            C10753e.m17244f(c10752d);
        }
    }

    /* renamed from: b */
    private final void m10013b(Message message) {
        C11266L c11266l;
        AbstractC6055s abstractC6055s;
        HandlerC6053q handlerC6053q;
        if (message.what == 1) {
            synchronized (((AbstractC6055s) this.f24097b).f24101b) {
                c11266l = (C11266L) ((AbstractC6055s) this.f24097b).f24103d.get();
                abstractC6055s = (AbstractC6055s) this.f24097b;
                handlerC6053q = (HandlerC6053q) abstractC6055s.f24105f;
            }
            if (c11266l == null || abstractC6055s != c11266l.m18488b() || handlerC6053q == null) {
                return;
            }
            c11266l.mo18490d((C11274U) message.obj);
            ((AbstractC6055s) this.f24097b).m10041b(c11266l, handlerC6053q);
            c11266l.mo18490d(null);
        }
    }

    /* renamed from: c */
    public void m10014c(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C6057u c6057u;
        AbstractC6055s abstractC6055s;
        HandlerC6053q handlerC6053q;
        boolean z8 = false;
        int i8 = 21;
        int i9 = 1;
        switch (this.f24096a) {
            case 0:
                if (message.what == 1) {
                    synchronized (((AbstractC6055s) this.f24097b).f24101b) {
                        c6057u = (C6057u) ((AbstractC6055s) this.f24097b).f24103d.get();
                        abstractC6055s = (AbstractC6055s) this.f24097b;
                        handlerC6053q = (HandlerC6053q) abstractC6055s.f24105f;
                    }
                    if (c6057u == null || abstractC6055s != c6057u.m10057b() || handlerC6053q == null) {
                        return;
                    }
                    c6057u.mo10061f((C3646a) message.obj);
                    ((AbstractC6055s) this.f24097b).m10040a(c6057u, handlerC6053q);
                    c6057u.mo10061f(null);
                    return;
                }
                return;
            case 1:
                int i10 = message.what;
                DialogC6255e dialogC6255e = (DialogC6255e) this.f24097b;
                if (i10 == 1) {
                    dialogC6255e.m10651i((List) message.obj);
                    return;
                }
                if (i10 == 2) {
                    if (dialogC6255e.f25135u.isEmpty()) {
                        dialogC6255e.m10654l(2);
                        HandlerC6053q handlerC6053q2 = dialogC6255e.f25131H;
                        handlerC6053q2.removeMessages(2);
                        handlerC6053q2.removeMessages(3);
                        handlerC6053q2.sendMessageDelayed(handlerC6053q2.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i10 == 3 && dialogC6255e.f25135u.isEmpty()) {
                    dialogC6255e.m10654l(3);
                    HandlerC6053q handlerC6053q3 = dialogC6255e.f25131H;
                    handlerC6053q3.removeMessages(2);
                    handlerC6053q3.removeMessages(3);
                    handlerC6053q3.removeMessages(1);
                    dialogC6255e.f25132r.m19253j(dialogC6255e.f25133s);
                    return;
                }
                return;
            case 2:
                if (message.what != 1) {
                    return;
                }
                List list = (List) message.obj;
                DialogC6234A dialogC6234A = (DialogC6234A) this.f24097b;
                dialogC6234A.getClass();
                dialogC6234A.f24970B = SystemClock.uptimeMillis();
                dialogC6234A.f24976v.clear();
                dialogC6234A.f24976v.addAll(list);
                dialogC6234A.f24977w.m10686f();
                return;
            case 3:
                int i11 = message.what;
                DialogC6247N dialogC6247N = (DialogC6247N) this.f24097b;
                if (i11 == 1) {
                    dialogC6247N.m10643p();
                    return;
                } else {
                    if (i11 == 2 && dialogC6247N.f25049I != null) {
                        dialogC6247N.f25049I = null;
                        dialogC6247N.m10644q();
                        return;
                    }
                    return;
                }
            case 4:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                Object obj2 = pair.second;
                int i12 = message.what;
                if (i12 != 1) {
                    if (i12 != 2) {
                        return;
                    }
                    C10121b c10121b = (C10121b) this.f24097b;
                    if (obj == c10121b.f43341w && c10121b.m16204k()) {
                        c10121b.f43341w = null;
                        if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                            c10121b.m16206m((Throwable) obj2, false);
                            return;
                        }
                        try {
                            byte[] mo8962E = c10121b.f43320b.mo8962E(c10121b.f43339u, (byte[]) obj2);
                            if (c10121b.f43340v != null && mo8962E != null && mo8962E.length != 0) {
                                c10121b.f43340v = mo8962E;
                            }
                            c10121b.f43333o = 4;
                            c10121b.m16202i(new C9091K6(i9));
                            return;
                        } catch (Exception e3) {
                            e = e3;
                            c10121b.m16206m(e, true);
                            return;
                        } catch (NoSuchMethodError e8) {
                            e = e8;
                            c10121b.m16206m(e, true);
                            return;
                        }
                    }
                    return;
                }
                C10121b c10121b2 = (C10121b) this.f24097b;
                if (obj == c10121b2.f43342x) {
                    if (c10121b2.f43333o == 2 || c10121b2.m16204k()) {
                        c10121b2.f43342x = null;
                        boolean z9 = obj2 instanceof Exception;
                        C7541b c7541b = c10121b2.f43321c;
                        if (z9) {
                            c7541b.m13064q((Exception) obj2, false);
                            return;
                        }
                        try {
                            c10121b2.f43320b.mo8967K((byte[]) obj2);
                            c7541b.f31040n = null;
                            HashSet hashSet = (HashSet) c7541b.f31039m;
                            AbstractC8318Q m13922p = AbstractC8318Q.m13922p(hashSet);
                            hashSet.clear();
                            C8316O listIterator = m13922p.listIterator(0);
                            while (listIterator.hasNext()) {
                                C10121b c10121b3 = (C10121b) listIterator.next();
                                if (c10121b3.m16207n()) {
                                    c10121b3.m16203j(true);
                                }
                            }
                            return;
                        } catch (Exception e9) {
                            c7541b.m13064q(e9, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                byte[] bArr = (byte[]) message.obj;
                if (bArr == null) {
                    return;
                }
                ArrayList arrayList = ((C10126g) this.f24097b).f43370x;
                int size = arrayList.size();
                int i13 = 0;
                while (i13 < size) {
                    Object obj3 = arrayList.get(i13);
                    i13++;
                    C10121b c10121b4 = (C10121b) obj3;
                    c10121b4.m16209p();
                    if (Arrays.equals(c10121b4.f43339u, bArr)) {
                        if (message.what == 2 && c10121b4.f43333o == 4) {
                            String str = AbstractC5617G.f22445a;
                            c10121b4.m16203j(false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 6:
                m10012a(message);
                return;
            case 7:
                C11114t0 c11114t0 = (C11114t0) message.obj;
                C0064d0 c0064d0 = (C0064d0) this.f24097b;
                if (c0064d0.m228x(c11114t0)) {
                    InterfaceC11111s0 interfaceC11111s0 = c11114t0.f47312e;
                    AbstractC3489c.m6427G(interfaceC11111s0);
                    interfaceC11111s0.mo15107a();
                    c0064d0.m201F(c11114t0);
                    return;
                }
                return;
            case 8:
                AbstractServiceC11307z abstractServiceC11307z = (AbstractServiceC11307z) this.f24097b;
                if (abstractServiceC11307z == null) {
                    removeCallbacksAndMessages(null);
                    return;
                }
                Bundle data = message.getData();
                int i14 = message.what;
                C10375b c10375b = abstractServiceC11307z.f48020n;
                switch (i14) {
                    case 3:
                        Bundle bundle = data.getBundle("data_options");
                        C11272S.m18495F(bundle);
                        ((AbstractServiceC11307z) c10375b.f44270n).f48025s.m10014c(new RunnableC11304w(c10375b, new C10375b(i8, message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundle));
                        return;
                    case 4:
                        ((AbstractServiceC11307z) c10375b.f44270n).f48025s.m10014c(new RunnableC6729o(c10375b, new C10375b(i8, message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), 2));
                        return;
                    case 5:
                        String string = data.getString("data_media_item_id");
                        C6442d c6442d = (C6442d) data.getParcelable("data_result_receiver");
                        C10375b c10375b2 = new C10375b(i8, message.replyTo);
                        c10375b.getClass();
                        if (TextUtils.isEmpty(string) || c6442d == null) {
                            return;
                        }
                        ((AbstractServiceC11307z) c10375b.f44270n).f48025s.m10014c(new RunnableC11305x(c10375b, c10375b2, string, c6442d));
                        return;
                    case 6:
                        Bundle bundle2 = data.getBundle("data_root_hints");
                        C11272S.m18495F(bundle2);
                        ((AbstractServiceC11307z) c10375b.f44270n).f48025s.m10014c(new RunnableC11306y(c10375b, new C10375b(i8, message.replyTo), data.getInt("data_calling_uid"), data.getString("data_package_name"), data.getInt("data_calling_pid"), bundle2));
                        return;
                    case 7:
                        ((AbstractServiceC11307z) c10375b.f44270n).f48025s.m10014c(new RunnableC10201z(c10375b, z8, new C10375b(i8, message.replyTo), 22));
                        return;
                    case 8:
                        Bundle bundle3 = data.getBundle("data_search_extras");
                        C11272S.m18495F(bundle3);
                        String string2 = data.getString("data_search_query");
                        C6442d c6442d2 = (C6442d) data.getParcelable("data_result_receiver");
                        C10375b c10375b3 = new C10375b(i8, message.replyTo);
                        c10375b.getClass();
                        if (TextUtils.isEmpty(string2) || c6442d2 == null) {
                            return;
                        }
                        ((AbstractServiceC11307z) c10375b.f44270n).f48025s.m10014c(new RunnableC11305x(c10375b, c10375b3, string2, bundle3, c6442d2));
                        return;
                    case 9:
                        Bundle bundle4 = data.getBundle("data_custom_action_extras");
                        C11272S.m18495F(bundle4);
                        String string3 = data.getString("data_custom_action");
                        C6442d c6442d3 = (C6442d) data.getParcelable("data_result_receiver");
                        C10375b c10375b4 = new C10375b(i8, message.replyTo);
                        c10375b.getClass();
                        if (TextUtils.isEmpty(string3) || c6442d3 == null) {
                            return;
                        }
                        ((AbstractServiceC11307z) c10375b.f44270n).f48025s.m10014c(new RunnableC11304w(c10375b, c10375b4, string3, bundle4, c6442d3));
                        return;
                    default:
                        Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                        return;
                }
            case 9:
                m10013b(message);
                return;
            case 10:
                int i15 = message.what;
                int i16 = message.arg1;
                Object obj4 = message.obj;
                Bundle peekData = message.peekData();
                C12090b c12090b = (C12090b) this.f24097b;
                C12077L c12077l = (C12077L) c12090b.f51007j.get(i16);
                if (c12077l == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                c12090b.f51007j.remove(i16);
                if (i15 == 3) {
                    c12077l.m19264b((Bundle) obj4);
                    return;
                } else {
                    if (i15 != 4) {
                        return;
                    }
                    C12077L.m19263a(peekData != null ? peekData.getString("error") : null, (Bundle) obj4);
                    return;
                }
            default:
                int i17 = message.what;
                AbstractC12103o abstractC12103o = (AbstractC12103o) this.f24097b;
                if (i17 != 1) {
                    if (i17 != 2) {
                        return;
                    }
                    abstractC12103o.f51056r = false;
                    abstractC12103o.mo19279f(abstractC12103o.f51055q);
                    return;
                }
                abstractC12103o.f51058t = false;
                C12108t c12108t = abstractC12103o.f51054p;
                if (c12108t != null) {
                    C0320d c0320d = abstractC12103o.f51057s;
                    C12112x c12112x = c12108t.f51067a;
                    C12114z m19339d = c12112x.m19339d(abstractC12103o);
                    if (m19339d != null) {
                        c12112x.m19349n(m19339d, c0320d);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j8) {
        switch (this.f24096a) {
            case 8:
                Bundle data = message.getData();
                ClassLoader classLoader = C11295n.class.getClassLoader();
                classLoader.getClass();
                data.setClassLoader(classLoader);
                data.putInt("data_calling_uid", Binder.getCallingUid());
                int callingPid = Binder.getCallingPid();
                if (callingPid > 0) {
                    data.putInt("data_calling_pid", callingPid);
                } else if (!data.containsKey("data_calling_pid")) {
                    data.putInt("data_calling_pid", -1);
                }
                break;
        }
        return super.sendMessageAtTime(message, j8);
    }

    public /* synthetic */ HandlerC6053q(int i8, Object obj) {
        this.f24096a = i8;
        this.f24097b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HandlerC6053q(Object obj, Looper looper, int i8) {
        super(looper);
        this.f24096a = i8;
        this.f24097b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC6053q(C12090b c12090b) {
        super(Looper.getMainLooper());
        this.f24096a = 10;
        this.f24097b = c12090b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC6053q(Looper looper, C0064d0 c0064d0) {
        super(looper);
        this.f24096a = 7;
        this.f24097b = c0064d0;
    }
}
