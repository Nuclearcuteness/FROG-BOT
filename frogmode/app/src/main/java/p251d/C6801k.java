package p251d;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.InterfaceC6228u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import p013B4.C0340b;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p192W3.RunnableC5244h;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6890a;
import p259d7.C6892c;
import p276g.C7330a;
import p276g.C7333d;
import p276g.C7334e;
import p276g.C7335f;
import p276g.C7337h;
import p276g.C7339j;
import p276g.InterfaceC7331b;
import p307j1.AbstractC8889a;
import p307j1.InterfaceC8890b;
import p307j1.InterfaceC8891c;
import p333m0.AbstractC10108l;

/* renamed from: d.k */
/* loaded from: classes.dex */
public final class C6801k {

    /* renamed from: a */
    public final LinkedHashMap f27253a = new LinkedHashMap();

    /* renamed from: b */
    public final LinkedHashMap f27254b = new LinkedHashMap();

    /* renamed from: c */
    public final LinkedHashMap f27255c = new LinkedHashMap();

    /* renamed from: d */
    public final ArrayList f27256d = new ArrayList();

    /* renamed from: e */
    public final transient LinkedHashMap f27257e = new LinkedHashMap();

    /* renamed from: f */
    public final LinkedHashMap f27258f = new LinkedHashMap();

    /* renamed from: g */
    public final Bundle f27259g = new Bundle();

    /* renamed from: h */
    public final /* synthetic */ AbstractActivityC6803m f27260h;

    public C6801k(AbstractActivityC6803m abstractActivityC6803m) {
        this.f27260h = abstractActivityC6803m;
    }

    /* renamed from: a */
    public final boolean m12124a(int i8, int i9, Intent intent) {
        String str = (String) this.f27253a.get(Integer.valueOf(i8));
        if (str == null) {
            return false;
        }
        C7333d c7333d = (C7333d) this.f27257e.get(str);
        if ((c7333d != null ? c7333d.f30109a : null) != null) {
            ArrayList arrayList = this.f27256d;
            if (arrayList.contains(str)) {
                c7333d.f30109a.mo186f(c7333d.f30110b.mo3607W(intent, i9));
                arrayList.remove(str);
                return true;
            }
        }
        this.f27258f.remove(str);
        this.f27259g.putParcelable(str, new C7330a(intent, i9));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m12125b(final int i8, AbstractC3487a abstractC3487a, Object obj) {
        Bundle bundle;
        final int i9;
        AbstractActivityC6803m abstractActivityC6803m = this.f27260h;
        final C5179E mo3606S = abstractC3487a.mo3606S(abstractActivityC6803m, obj);
        if (mo3606S != null) {
            final int i10 = 0;
            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: d.j

                /* renamed from: n */
                public final /* synthetic */ C6801k f27250n;

                {
                    this.f27250n = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            C6801k c6801k = this.f27250n;
                            AbstractC5444k.m9028h(c6801k, "this$0");
                            Object m8665o = ((C5179E) mo3606S).m8665o();
                            String str = (String) c6801k.f27253a.get(Integer.valueOf(i8));
                            if (str != null) {
                                C7333d c7333d = (C7333d) c6801k.f27257e.get(str);
                                if ((c7333d != null ? c7333d.f30109a : null) != null) {
                                    InterfaceC7331b interfaceC7331b = c7333d.f30109a;
                                    if (c6801k.f27256d.remove(str)) {
                                        interfaceC7331b.mo186f(m8665o);
                                        break;
                                    }
                                } else {
                                    c6801k.f27259g.remove(str);
                                    c6801k.f27258f.put(str, m8665o);
                                    break;
                                }
                            }
                            break;
                        default:
                            C6801k c6801k2 = this.f27250n;
                            AbstractC5444k.m9028h(c6801k2, "this$0");
                            IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) mo3606S;
                            AbstractC5444k.m9028h(sendIntentException, "$e");
                            c6801k2.m12124a(i8, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                            break;
                    }
                }
            });
            return;
        }
        Intent mo3605K = abstractC3487a.mo3605K(abstractActivityC6803m, obj);
        if (mo3605K.getExtras() != null) {
            Bundle extras = mo3605K.getExtras();
            AbstractC5444k.m9025e(extras);
            if (extras.getClassLoader() == null) {
                mo3605K.setExtrasClassLoader(abstractActivityC6803m.getClassLoader());
            }
        }
        if (mo3605K.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = mo3605K.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            mo3605K.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(mo3605K.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(mo3605K.getAction())) {
                abstractActivityC6803m.startActivityForResult(mo3605K, i8, bundle2);
                return;
            }
            C7339j c7339j = (C7339j) mo3605K.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                AbstractC5444k.m9025e(c7339j);
                i9 = i8;
            } catch (IntentSender.SendIntentException e3) {
                e = e3;
                i9 = i8;
            }
            try {
                abstractActivityC6803m.startIntentSenderForResult(c7339j.m12671d(), i9, c7339j.m12668a(), c7339j.m12669b(), c7339j.m12670c(), 0, bundle2);
                return;
            } catch (IntentSender.SendIntentException e8) {
                e = e8;
                final IntentSender.SendIntentException sendIntentException = e;
                final int i11 = 1;
                new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: d.j

                    /* renamed from: n */
                    public final /* synthetic */ C6801k f27250n;

                    {
                        this.f27250n = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                C6801k c6801k = this.f27250n;
                                AbstractC5444k.m9028h(c6801k, "this$0");
                                Object m8665o = ((C5179E) sendIntentException).m8665o();
                                String str = (String) c6801k.f27253a.get(Integer.valueOf(i9));
                                if (str != null) {
                                    C7333d c7333d = (C7333d) c6801k.f27257e.get(str);
                                    if ((c7333d != null ? c7333d.f30109a : null) != null) {
                                        InterfaceC7331b interfaceC7331b = c7333d.f30109a;
                                        if (c6801k.f27256d.remove(str)) {
                                            interfaceC7331b.mo186f(m8665o);
                                            break;
                                        }
                                    } else {
                                        c6801k.f27259g.remove(str);
                                        c6801k.f27258f.put(str, m8665o);
                                        break;
                                    }
                                }
                                break;
                            default:
                                C6801k c6801k2 = this.f27250n;
                                AbstractC5444k.m9028h(c6801k2, "this$0");
                                IntentSender.SendIntentException sendIntentException2 = (IntentSender.SendIntentException) sendIntentException;
                                AbstractC5444k.m9028h(sendIntentException2, "$e");
                                c6801k2.m12124a(i9, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException2));
                                break;
                        }
                    }
                });
                return;
            }
        }
        String[] stringArrayExtra = mo3605K.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i12 = 0; i12 < stringArrayExtra.length; i12++) {
            if (TextUtils.isEmpty(stringArrayExtra[i12])) {
                throw new IllegalArgumentException(AbstractC5147m.m8448s(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i12], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i12));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i13 = 0;
            for (int i14 = 0; i14 < stringArrayExtra.length; i14++) {
                if (!hashSet.contains(Integer.valueOf(i14))) {
                    strArr[i13] = stringArrayExtra[i14];
                    i13++;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (abstractActivityC6803m instanceof InterfaceC8891c) {
            }
            AbstractC8889a.m14764d(abstractActivityC6803m, stringArrayExtra, i8);
        } else if (abstractActivityC6803m instanceof InterfaceC8890b) {
            new Handler(Looper.getMainLooper()).post(new RunnableC5244h(strArr, abstractActivityC6803m, i8, 3));
        }
    }

    /* renamed from: c */
    public final C7337h m12126c(String str, AbstractC3487a abstractC3487a, InterfaceC7331b interfaceC7331b) {
        AbstractC5444k.m9028h(str, "key");
        m12127d(str);
        this.f27257e.put(str, new C7333d(interfaceC7331b, abstractC3487a));
        LinkedHashMap linkedHashMap = this.f27258f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            interfaceC7331b.mo186f(obj);
        }
        Bundle bundle = this.f27259g;
        C7330a c7330a = (C7330a) AbstractC10108l.m16127f0(str, bundle);
        if (c7330a != null) {
            bundle.remove(str);
            interfaceC7331b.mo186f(abstractC3487a.mo3607W(c7330a.f30103n, c7330a.f30102m));
        }
        return new C7337h(this, str, abstractC3487a);
    }

    /* renamed from: d */
    public final void m12127d(String str) {
        LinkedHashMap linkedHashMap = this.f27254b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        Iterator it = ((C6890a) AbstractC6904o.m12203p0(new C6892c(C7335f.f30113n, new C0340b(20)))).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            int intValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f27253a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                int intValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue2), str);
                linkedHashMap.put(str, Integer.valueOf(intValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* renamed from: e */
    public final void m12128e(String str) {
        Integer num;
        AbstractC5444k.m9028h(str, "key");
        if (!this.f27256d.contains(str) && (num = (Integer) this.f27254b.remove(str)) != null) {
            this.f27253a.remove(num);
        }
        this.f27257e.remove(str);
        LinkedHashMap linkedHashMap = this.f27258f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder m8452w = AbstractC5147m.m8452w("Dropping pending result for request ", str, ": ");
            m8452w.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", m8452w.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f27259g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C7330a) AbstractC10108l.m16127f0(str, bundle)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f27255c;
        C7334e c7334e = (C7334e) linkedHashMap2.get(str);
        if (c7334e != null) {
            ArrayList arrayList = c7334e.f30112b;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                c7334e.f30111a.mo5286e((InterfaceC6228u) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
