package p436y3;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import p304j$.util.Objects;
import p384s.C10825e;
import p386s1.C10872b;
import p419w3.C11728C;

/* renamed from: y3.A */
/* loaded from: classes3.dex */
public final class C12066A {

    /* renamed from: a */
    public final C12114z f50907a;

    /* renamed from: b */
    public final String f50908b;

    /* renamed from: c */
    public final String f50909c;

    /* renamed from: d */
    public String f50910d;

    /* renamed from: e */
    public String f50911e;

    /* renamed from: f */
    public Uri f50912f;

    /* renamed from: g */
    public boolean f50913g;

    /* renamed from: h */
    public int f50914h;

    /* renamed from: i */
    public boolean f50915i;

    /* renamed from: k */
    public int f50917k;

    /* renamed from: l */
    public int f50918l;

    /* renamed from: m */
    public int f50919m;

    /* renamed from: n */
    public int f50920n;

    /* renamed from: o */
    public int f50921o;

    /* renamed from: p */
    public int f50922p;

    /* renamed from: r */
    public Bundle f50924r;

    /* renamed from: s */
    public IntentSender f50925s;

    /* renamed from: t */
    public C12097i f50926t;

    /* renamed from: v */
    public C10825e f50928v;

    /* renamed from: j */
    public final ArrayList f50916j = new ArrayList();

    /* renamed from: q */
    public int f50923q = -1;

    /* renamed from: u */
    public ArrayList f50927u = new ArrayList();

    public C12066A(C12114z c12114z, String str, String str2) {
        this.f50907a = c12114z;
        this.f50908b = str;
        this.f50909c = str2;
    }

    /* renamed from: a */
    public static AbstractC12101m m19224a() {
        C12068C.m19243b();
        AbstractC12102n abstractC12102n = C12068C.m19244c().f51100u;
        if (abstractC12102n instanceof AbstractC12101m) {
            return (AbstractC12101m) abstractC12102n;
        }
        return null;
    }

    /* renamed from: b */
    public final C11728C m19225b(C12066A c12066a) {
        if (c12066a == null) {
            throw new NullPointerException("route must not be null");
        }
        C10825e c10825e = this.f50928v;
        if (c10825e == null) {
            return null;
        }
        String str = c12066a.f50909c;
        if (!c10825e.containsKey(str)) {
            return null;
        }
        return new C11728C(4, (C12100l) this.f50928v.get(str));
    }

    /* renamed from: c */
    public final AbstractC12103o m19226c() {
        C12114z c12114z = this.f50907a;
        c12114z.getClass();
        C12068C.m19243b();
        return c12114z.f51116a;
    }

    /* renamed from: d */
    public final boolean m19227d() {
        C12068C.m19243b();
        C12066A c12066a = C12068C.m19244c().f51097r;
        if (c12066a != null) {
            return (c12066a == this) || this.f50919m == 3 || (TextUtils.equals(((ComponentName) m19226c().f51052n.f49597n).getPackageName(), "android") && m19236m("android.media.intent.category.LIVE_AUDIO") && !m19236m("android.media.intent.category.LIVE_VIDEO"));
        }
        throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
    }

    /* renamed from: e */
    public final boolean m19228e() {
        return Collections.unmodifiableList(this.f50927u).size() >= 1;
    }

    /* renamed from: f */
    public final boolean m19229f() {
        return this.f50926t != null && this.f50913g;
    }

    /* renamed from: g */
    public final boolean m19230g() {
        C12068C.m19243b();
        return C12068C.m19244c().m19340e() == this;
    }

    /* renamed from: h */
    public final boolean m19231h(C12104p c12104p) {
        if (c12104p == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        C12068C.m19243b();
        ArrayList arrayList = this.f50916j;
        if (arrayList != null) {
            c12104p.m19330a();
            if (!c12104p.f51061b.isEmpty()) {
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        Iterator it = c12104p.f51061b.iterator();
                        while (it.hasNext()) {
                            if (intentFilter.hasCategory((String) it.next())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0102, code lost:
    
        if (r7.hasNext() == false) goto L69;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m19232i(C12097i c12097i) {
        int i8;
        C12066A c12066a;
        int countActions;
        if (this.f50926t == c12097i) {
            return 0;
        }
        this.f50926t = c12097i;
        if (c12097i == null) {
            return 0;
        }
        String str = this.f50910d;
        Bundle bundle = c12097i.f51033a;
        if (Objects.equals(str, bundle.getString("name"))) {
            i8 = 0;
        } else {
            this.f50910d = bundle.getString("name");
            i8 = 1;
        }
        if (!Objects.equals(this.f50911e, bundle.getString("status"))) {
            this.f50911e = bundle.getString("status");
            i8 = 1;
        }
        Uri uri = this.f50912f;
        String string = bundle.getString("iconUri");
        if (!Objects.equals(uri, string == null ? null : Uri.parse(string))) {
            String string2 = bundle.getString("iconUri");
            this.f50912f = string2 == null ? null : Uri.parse(string2);
            i8 = 1;
        }
        if (this.f50913g != bundle.getBoolean("enabled", true)) {
            this.f50913g = bundle.getBoolean("enabled", true);
            i8 = 1;
        }
        if (this.f50914h != bundle.getInt("connectionState", 0)) {
            this.f50914h = bundle.getInt("connectionState", 0);
            i8 = 1;
        }
        ArrayList arrayList = this.f50916j;
        ArrayList m19320b = c12097i.m19320b();
        if (arrayList != m19320b) {
            if (arrayList != null) {
                ListIterator listIterator = arrayList.listIterator();
                ListIterator listIterator2 = m19320b.listIterator();
                loop0: while (listIterator.hasNext() && listIterator2.hasNext()) {
                    IntentFilter intentFilter = (IntentFilter) listIterator.next();
                    IntentFilter intentFilter2 = (IntentFilter) listIterator2.next();
                    if (intentFilter != intentFilter2) {
                        if (intentFilter == null || intentFilter2 == null || (countActions = intentFilter.countActions()) != intentFilter2.countActions()) {
                            break;
                        }
                        int i9 = 0;
                        while (true) {
                            if (i9 >= countActions) {
                                int countCategories = intentFilter.countCategories();
                                if (countCategories != intentFilter2.countCategories()) {
                                    break;
                                }
                                for (int i10 = 0; i10 < countCategories; i10++) {
                                    if (!intentFilter.getCategory(i10).equals(intentFilter2.getCategory(i10))) {
                                        break loop0;
                                    }
                                }
                            } else {
                                if (!intentFilter.getAction(i9).equals(intentFilter2.getAction(i9))) {
                                    break loop0;
                                }
                                i9++;
                            }
                        }
                    }
                }
                if (!listIterator.hasNext()) {
                }
            }
            arrayList.clear();
            arrayList.addAll(c12097i.m19320b());
            i8 = 1;
        }
        if (this.f50917k != bundle.getInt("playbackType", 1)) {
            this.f50917k = bundle.getInt("playbackType", 1);
            i8 = 1;
        }
        if (this.f50918l != bundle.getInt("playbackStream", -1)) {
            this.f50918l = bundle.getInt("playbackStream", -1);
            i8 = 1;
        }
        if (this.f50919m != bundle.getInt("deviceType")) {
            this.f50919m = bundle.getInt("deviceType");
            i8 = 1;
        }
        int i11 = 3;
        if (this.f50920n != bundle.getInt("volumeHandling", 0)) {
            this.f50920n = bundle.getInt("volumeHandling", 0);
            i8 = 3;
        }
        if (this.f50921o != bundle.getInt("volume")) {
            this.f50921o = bundle.getInt("volume");
            i8 = 3;
        }
        if (this.f50922p != bundle.getInt("volumeMax")) {
            this.f50922p = bundle.getInt("volumeMax");
        } else {
            i11 = i8;
        }
        if (this.f50923q != bundle.getInt("presentationDisplayId", -1)) {
            this.f50923q = bundle.getInt("presentationDisplayId", -1);
            i11 |= 5;
        }
        if (!Objects.equals(this.f50924r, bundle.getBundle("extras"))) {
            this.f50924r = bundle.getBundle("extras");
            i11 |= 1;
        }
        if (!Objects.equals(this.f50925s, (IntentSender) bundle.getParcelable("settingsIntent"))) {
            this.f50925s = (IntentSender) bundle.getParcelable("settingsIntent");
            i11 |= 1;
        }
        if (this.f50915i != bundle.getBoolean("canDisconnect", false)) {
            this.f50915i = bundle.getBoolean("canDisconnect", false);
            i11 |= 5;
        }
        ArrayList m19321c = c12097i.m19321c();
        ArrayList arrayList2 = new ArrayList();
        boolean z8 = m19321c.size() != this.f50927u.size();
        if (!m19321c.isEmpty()) {
            C12112x m19244c = C12068C.m19244c();
            int size = m19321c.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = m19321c.get(i12);
                i12++;
                m19244c.getClass();
                String str2 = (String) m19244c.f51088i.get(new C10872b(((ComponentName) this.f50907a.f51119d.f49597n).flattenToShortString(), (String) obj));
                ArrayList arrayList3 = m19244c.f51087h;
                int size2 = arrayList3.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size2) {
                        c12066a = null;
                        break;
                    }
                    Object obj2 = arrayList3.get(i13);
                    i13++;
                    c12066a = (C12066A) obj2;
                    if (c12066a.f50909c.equals(str2)) {
                        break;
                    }
                }
                if (c12066a != null) {
                    arrayList2.add(c12066a);
                    if (!z8 && !this.f50927u.contains(c12066a)) {
                        z8 = true;
                    }
                }
            }
        }
        if (!z8) {
            return i11;
        }
        this.f50927u = arrayList2;
        return i11 | 1;
    }

    /* renamed from: j */
    public final void m19233j(int i8) {
        AbstractC12102n abstractC12102n;
        AbstractC12102n abstractC12102n2;
        C12068C.m19243b();
        C12112x m19244c = C12068C.m19244c();
        int min = Math.min(this.f50922p, Math.max(0, i8));
        if (this == m19244c.f51099t && (abstractC12102n2 = m19244c.f51100u) != null) {
            abstractC12102n2.mo19267f(min);
            return;
        }
        HashMap hashMap = m19244c.f51103x;
        if (hashMap.isEmpty() || (abstractC12102n = (AbstractC12102n) hashMap.get(this.f50909c)) == null) {
            return;
        }
        abstractC12102n.mo19267f(min);
    }

    /* renamed from: k */
    public final void m19234k(int i8) {
        AbstractC12102n abstractC12102n;
        AbstractC12102n abstractC12102n2;
        C12068C.m19243b();
        if (i8 != 0) {
            C12112x m19244c = C12068C.m19244c();
            if (this == m19244c.f51099t && (abstractC12102n2 = m19244c.f51100u) != null) {
                abstractC12102n2.mo19270i(i8);
                return;
            }
            HashMap hashMap = m19244c.f51103x;
            if (hashMap.isEmpty() || (abstractC12102n = (AbstractC12102n) hashMap.get(this.f50909c)) == null) {
                return;
            }
            abstractC12102n.mo19270i(i8);
        }
    }

    /* renamed from: l */
    public final void m19235l() {
        C12068C.m19243b();
        C12068C.m19244c().m19345j(this, 3);
    }

    /* renamed from: m */
    public final boolean m19236m(String str) {
        C12068C.m19243b();
        ArrayList arrayList = this.f50916j;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((IntentFilter) arrayList.get(i8)).hasCategory(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public final void m19237n(ArrayList arrayList) {
        this.f50927u.clear();
        int i8 = 0;
        if (this.f50928v == null) {
            this.f50928v = new C10825e(0);
        }
        this.f50928v.clear();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C12100l c12100l = (C12100l) obj;
            C12066A m19354a = this.f50907a.m19354a(c12100l.f51041a.m19322d());
            if (m19354a != null) {
                this.f50928v.put(m19354a.f50909c, c12100l);
                int i9 = c12100l.f51042b;
                if (i9 == 2 || i9 == 3) {
                    this.f50927u.add(m19354a);
                }
            }
        }
        C12068C.m19244c().f51093n.m19335b(259, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
        sb.append(this.f50909c);
        sb.append(", name=");
        sb.append(this.f50910d);
        sb.append(", description=");
        sb.append(this.f50911e);
        sb.append(", iconUri=");
        sb.append(this.f50912f);
        sb.append(", enabled=");
        sb.append(this.f50913g);
        sb.append(", connectionState=");
        sb.append(this.f50914h);
        sb.append(", canDisconnect=");
        sb.append(this.f50915i);
        sb.append(", playbackType=");
        sb.append(this.f50917k);
        sb.append(", playbackStream=");
        sb.append(this.f50918l);
        sb.append(", deviceType=");
        sb.append(this.f50919m);
        sb.append(", volumeHandling=");
        sb.append(this.f50920n);
        sb.append(", volume=");
        sb.append(this.f50921o);
        sb.append(", volumeMax=");
        sb.append(this.f50922p);
        sb.append(", presentationDisplayId=");
        sb.append(this.f50923q);
        sb.append(", extras=");
        sb.append(this.f50924r);
        sb.append(", settingsIntent=");
        sb.append(this.f50925s);
        sb.append(", providerPackageName=");
        sb.append(((ComponentName) this.f50907a.f51119d.f49597n).getPackageName());
        if (m19228e()) {
            sb.append(", members=[");
            int size = this.f50927u.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (i8 > 0) {
                    sb.append(", ");
                }
                if (this.f50927u.get(i8) != this) {
                    sb.append(((C12066A) this.f50927u.get(i8)).f50909c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
