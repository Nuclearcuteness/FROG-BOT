package p037E2;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Messenger;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.ListView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.anilili.playback.EpisodeDownloadService;
import com.frogmode.skeleton.ListeningService;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import org.chromium.net.C10375b;
import org.chromium.net.UrlRequest;
import p020C2.C0445e;
import p026D.C0482E;
import p038E3.AbstractC0744E;
import p038E3.AbstractC0762X;
import p038E3.C0771d;
import p038E3.C0777g;
import p038E3.C0779h;
import p038E3.C0780i;
import p038E3.C0784m;
import p038E3.RunnableC0769c;
import p050F6.AbstractC1149r;
import p067H5.C1483j;
import p071I1.AbstractComponentCallbacksC1710u;
import p071I1.DialogInterfaceOnCancelListenerC1705p;
import p083J5.C1942n;
import p101L5.C2959a;
import p109M4.C3057n0;
import p110M5.InterfaceC3084c;
import p118N5.AbstractDialogInterfaceOnCancelListenerC3193m;
import p118N5.BinderC3178A;
import p118N5.C3196p;
import p125O4.C3345Y;
import p125O4.C3467y0;
import p195W6.AbstractC5444k;
import p279g2.C7402D;
import p293h7.C7691l;
import p302i7.AbstractC8384f;
import p320k5.C9301h3;
import p323l.C9548e;
import p358p.C10457j;
import p358p.C10476r0;
import p384s.C10825e;
import p394t1.AbstractC10914J;
import p395t2.C10979b;
import p395t2.C10989l;
import p403u3.C11297p;
import p417w1.C11710a;
import p417w1.ViewOnTouchListenerC11713d;
import p436y3.C12082Q;
import p436y3.C12112x;
import p442z0.AbstractC12295c;

/* renamed from: E2.n */
/* loaded from: classes3.dex */
public final class RunnableC0732n implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f2564m;

    /* renamed from: n */
    public final Object f2565n;

    public /* synthetic */ RunnableC0732n(int i8, Object obj) {
        this.f2564m = i8;
        this.f2565n = obj;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [E2.m, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i8;
        C10457j c10457j;
        long j8 = 0;
        switch (this.f2564m) {
            case 0:
                this.f2565n.mo240a();
                return;
            case 1:
                C0784m c0784m = (C0784m) this.f2565n;
                int i9 = c0784m.f2774A;
                ValueAnimator valueAnimator = c0784m.f2801z;
                if (i9 != 1) {
                    i8 = 2;
                    if (i9 != 2) {
                        return;
                    }
                } else {
                    i8 = 2;
                    valueAnimator.cancel();
                }
                c0784m.f2774A = 3;
                float[] fArr = new float[i8];
                fArr[0] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fArr[1] = 0.0f;
                valueAnimator.setFloatValues(fArr);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 2:
                RecyclerView recyclerView = (RecyclerView) this.f2565n;
                AbstractC0744E abstractC0744E = recyclerView.f25317V;
                if (abstractC0744E != null) {
                    C0780i c0780i = (C0780i) abstractC0744E;
                    ArrayList arrayList = c0780i.f2757h;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c0780i.f2759j;
                    boolean isEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c0780i.f2760k;
                    boolean isEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c0780i.f2758i;
                    boolean isEmpty4 = arrayList4.isEmpty();
                    if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                        int size = arrayList.size();
                        int i10 = 0;
                        while (true) {
                            long j9 = c0780i.f2594d;
                            if (i10 < size) {
                                Object obj = arrayList.get(i10);
                                i10++;
                                AbstractC0762X abstractC0762X = (AbstractC0762X) obj;
                                View view = abstractC0762X.f2660a;
                                ArrayList arrayList5 = arrayList;
                                ViewPropertyAnimator animate = view.animate();
                                c0780i.f2766q.add(abstractC0762X);
                                animate.setDuration(j9).alpha(0.0f).setListener(new C0771d(c0780i, abstractC0762X, animate, view)).start();
                                arrayList = arrayList5;
                                isEmpty2 = isEmpty2;
                            } else {
                                boolean z8 = isEmpty2;
                                arrayList.clear();
                                if (!z8) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList2);
                                    c0780i.f2762m.add(arrayList6);
                                    arrayList2.clear();
                                    RunnableC0769c runnableC0769c = new RunnableC0769c(c0780i, arrayList6, 0);
                                    if (isEmpty) {
                                        runnableC0769c.run();
                                    } else {
                                        View view2 = ((C0779h) arrayList6.get(0)).f2750a.f2660a;
                                        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                                        view2.postOnAnimationDelayed(runnableC0769c, j9);
                                    }
                                }
                                if (!isEmpty3) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList3);
                                    c0780i.f2763n.add(arrayList7);
                                    arrayList3.clear();
                                    RunnableC0769c runnableC0769c2 = new RunnableC0769c(c0780i, arrayList7, 1);
                                    if (isEmpty) {
                                        runnableC0769c2.run();
                                    } else {
                                        View view3 = ((C0777g) arrayList7.get(0)).f2740a.f2660a;
                                        WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                                        view3.postOnAnimationDelayed(runnableC0769c2, j9);
                                    }
                                }
                                if (!isEmpty4) {
                                    ArrayList arrayList8 = new ArrayList();
                                    arrayList8.addAll(arrayList4);
                                    c0780i.f2761l.add(arrayList8);
                                    arrayList4.clear();
                                    RunnableC0769c runnableC0769c3 = new RunnableC0769c(c0780i, arrayList8, 2);
                                    if (isEmpty && z8 && isEmpty3) {
                                        runnableC0769c3.run();
                                    } else {
                                        if (isEmpty) {
                                            j9 = 0;
                                        }
                                        long max = Math.max(!z8 ? c0780i.f2595e : 0L, !isEmpty3 ? c0780i.f2596f : 0L) + j9;
                                        View view4 = ((AbstractC0762X) arrayList8.get(0)).f2660a;
                                        WeakHashMap weakHashMap3 = AbstractC10914J.f46500a;
                                        view4.postOnAnimationDelayed(runnableC0769c3, max);
                                    }
                                }
                            }
                        }
                    }
                }
                recyclerView.f25350v0 = false;
                return;
            case 3:
                ((StaggeredGridLayoutManager) this.f2565n).m10799t0();
                return;
            case 4:
                ((C1483j) this.f2565n).m3178g(false);
                return;
            case 5:
                DialogInterfaceOnCancelListenerC1705p dialogInterfaceOnCancelListenerC1705p = (DialogInterfaceOnCancelListenerC1705p) this.f2565n;
                dialogInterfaceOnCancelListenerC1705p.f6014i0.onDismiss(dialogInterfaceOnCancelListenerC1705p.f6022q0);
                return;
            case 6:
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = (AbstractComponentCallbacksC1710u) this.f2565n;
                if (abstractComponentCallbacksC1710u.f6062U != null) {
                    abstractComponentCallbacksC1710u.m3748f().getClass();
                    return;
                }
                return;
            case 7:
                C1942n c1942n = (C1942n) this.f2565n;
                synchronized (C1942n.f7002i) {
                    try {
                        if (c1942n.m3998d()) {
                            c1942n.m4000f(15);
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 8:
                ((C3196p) this.f2565n).m5590f();
                return;
            case 9:
                InterfaceC3084c interfaceC3084c = ((C3196p) ((C0445e) this.f2565n).f1553n).f11536f;
                interfaceC3084c.mo5468x(interfaceC3084c.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 10:
                ((BinderC3178A) this.f2565n).f11492l.m5601b(new C2959a(4));
                return;
            case 11:
                throw null;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C3467y0.f12539a.m6273p((EpisodeDownloadService) this.f2565n);
                C10989l c10989l = C3467y0.f12562x;
                if (c10989l == null) {
                    AbstractC5444k.m9032l("manager");
                    throw null;
                }
                List list = c10989l.f46711m;
                AbstractC5444k.m9027g(list, "getCurrentDownloads(...)");
                ArrayList arrayList9 = new ArrayList();
                for (Object obj2 : list) {
                    if (((C10979b) obj2).f46638b == 2) {
                        arrayList9.add(obj2);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList9.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList9.get(i11);
                    i11++;
                    linkedHashSet.add(((C10979b) obj3).f46637a.f46720m);
                }
                int size3 = arrayList9.size();
                long j10 = 0;
                int i12 = 0;
                while (i12 < size3) {
                    Object obj4 = arrayList9.get(i12);
                    i12++;
                    j10 += ((C10979b) obj4).f46644h.f46714a;
                    j8 = j8;
                }
                long j11 = j8;
                if (!arrayList9.isEmpty()) {
                    EpisodeDownloadService episodeDownloadService = (EpisodeDownloadService) this.f2565n;
                    long j12 = episodeDownloadService.f26553y;
                    long j13 = elapsedRealtime - episodeDownloadService.f26552x;
                    if (j13 >= j11) {
                        j11 = j13;
                    }
                    episodeDownloadService.f26553y = j12 + j11;
                }
                EpisodeDownloadService episodeDownloadService2 = (EpisodeDownloadService) this.f2565n;
                episodeDownloadService2.f26552x = elapsedRealtime;
                C3345Y c3345y = episodeDownloadService2.f26554z;
                c3345y.getClass();
                if (linkedHashSet.isEmpty() || !linkedHashSet.equals(c3345y.f12038c)) {
                    c3345y.f12038c = linkedHashSet;
                    c3345y.f12036a = j10;
                    c3345y.f12037b = elapsedRealtime;
                } else {
                    long j14 = c3345y.f12036a;
                    if (j10 < j14 || j10 - j14 >= 1048576) {
                        c3345y.f12038c = linkedHashSet;
                        c3345y.f12036a = j10;
                        c3345y.f12037b = elapsedRealtime;
                    } else if (elapsedRealtime - c3345y.f12037b >= 300000) {
                        c3345y.f12038c = linkedHashSet;
                        c3345y.f12036a = j10;
                        c3345y.f12037b = elapsedRealtime;
                        EpisodeDownloadService episodeDownloadService3 = (EpisodeDownloadService) this.f2565n;
                        int size4 = arrayList9.size();
                        int i13 = 0;
                        while (i13 < size4) {
                            Object obj5 = arrayList9.get(i13);
                            i13++;
                            C10979b c10979b = (C10979b) obj5;
                            C3467y0.f12539a.m6273p(episodeDownloadService3);
                            C10989l c10989l2 = C3467y0.f12562x;
                            if (c10989l2 == null) {
                                AbstractC5444k.m9032l("manager");
                                throw null;
                            }
                            String str = c10979b.f46637a.f46720m;
                            int i14 = EpisodeDownloadService.f26548C;
                            c10989l2.m17966d(3, str);
                        }
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        ArrayList arrayList10 = new ArrayList(AbstractC1149r.m2354q0(arrayList9, 10));
                        int size5 = arrayList9.size();
                        int i15 = 0;
                        while (i15 < size5) {
                            Object obj6 = arrayList9.get(i15);
                            i15++;
                            arrayList10.add(((C10979b) obj6).f46637a.f46720m);
                        }
                        c3057n0.m5415e("Episode downloads paused after no progress ids=" + arrayList10);
                    }
                }
                if (Build.VERSION.SDK_INT < 35 || ((EpisodeDownloadService) this.f2565n).f26553y < 19800000) {
                    ((EpisodeDownloadService) this.f2565n).f26551w.postDelayed(this, 60000L);
                    return;
                } else {
                    C3057n0.f11008a.m5415e("Episode download service reached proactive runtime limit");
                    ((EpisodeDownloadService) this.f2565n).m11586f(null);
                    return;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC8384f.m14012a((C7691l) this.f2565n);
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C9301h3 c9301h3 = ListeningService.f26594y;
                ListeningService listeningService = (ListeningService) this.f2565n;
                listeningService.m11598i();
                C7402D c7402d = listeningService.f26596s;
                if (c7402d == null) {
                    AbstractC5444k.m9032l("player");
                    throw null;
                }
                if (c7402d.mo5673N()) {
                    listeningService.f26599v.postDelayed(this, 5000L);
                    return;
                }
                return;
            case AbstractC12295c.f51960e /* 15 */:
                C9548e c9548e = (C9548e) this.f2565n;
                c9548e.m15824a(true);
                c9548e.invalidateSelf();
                return;
            case 16:
                C10476r0 c10476r0 = (C10476r0) this.f2565n;
                c10476r0.f44550x = null;
                c10476r0.drawableStateChanged();
                return;
            case 17:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f2565n;
                if (searchView$SearchAutoComplete.f24240r) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f24240r = false;
                    return;
                }
                return;
            case 18:
                ActionMenuView actionMenuView = ((Toolbar) this.f2565n).f24271m;
                if (actionMenuView == null || (c10457j = actionMenuView.f24220F) == null) {
                    return;
                }
                c10457j.m16757l();
                return;
            case 19:
                try {
                    ((Runnable) this.f2565n).run();
                    return;
                } catch (Exception e3) {
                    Log.e("TransportRuntime.".concat("Executor"), "Background execution failure.", e3);
                    return;
                }
            case 20:
                C11297p c11297p = (C11297p) this.f2565n;
                C10825e c10825e = c11297p.f47995g.f48023q;
                C10375b c10375b = c11297p.f47993e;
                c10375b.getClass();
                c10825e.remove(((Messenger) c10375b.f44270n).getBinder());
                return;
            case 21:
                ViewOnTouchListenerC11713d viewOnTouchListenerC11713d = (ViewOnTouchListenerC11713d) this.f2565n;
                if (viewOnTouchListenerC11713d.f49562A) {
                    boolean z9 = viewOnTouchListenerC11713d.f49577y;
                    C11710a c11710a = viewOnTouchListenerC11713d.f49565m;
                    if (z9) {
                        viewOnTouchListenerC11713d.f49577y = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c11710a.f49556e = currentAnimationTimeMillis;
                        c11710a.f49558g = -1L;
                        c11710a.f49557f = currentAnimationTimeMillis;
                        c11710a.f49559h = 0.5f;
                    }
                    if ((c11710a.f49558g > 0 && AnimationUtils.currentAnimationTimeMillis() > c11710a.f49558g + c11710a.f49560i) || !viewOnTouchListenerC11713d.m18931e()) {
                        viewOnTouchListenerC11713d.f49562A = false;
                        return;
                    }
                    boolean z10 = viewOnTouchListenerC11713d.f49578z;
                    ListView listView = viewOnTouchListenerC11713d.f49567o;
                    if (z10) {
                        viewOnTouchListenerC11713d.f49578z = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (c11710a.f49557f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float m18922a = c11710a.m18922a(currentAnimationTimeMillis2);
                    long j15 = currentAnimationTimeMillis2 - c11710a.f49557f;
                    c11710a.f49557f = currentAnimationTimeMillis2;
                    viewOnTouchListenerC11713d.f49564C.scrollListBy((int) (j15 * ((m18922a * 4.0f) + ((-4.0f) * m18922a * m18922a)) * c11710a.f49555d));
                    WeakHashMap weakHashMap4 = AbstractC10914J.f46500a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 22:
                ((C12112x) this.f2565n).m19347l();
                return;
            default:
                ((C12082Q) this.f2565n).m19286a();
                return;
        }
    }

    public RunnableC0732n(AbstractDialogInterfaceOnCancelListenerC3193m abstractDialogInterfaceOnCancelListenerC3193m, C0482E c0482e) {
        this.f2564m = 11;
        this.f2565n = c0482e;
    }
}
