package p159S4;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p026D.C0513u;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p044F0.C1012Z;
import p050F6.C1119A;
import p093K6.C2715b;
import p100L4.EnumC2932r;
import p109M4.C3057n0;
import p117N4.EnumC3170a;
import p129P.AbstractC3489c;
import p140Q3.AbstractC3656a;
import p141Q4.C3679c;
import p150R4.C3896h3;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4878a;
import p184V4.C5000n1;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5089I;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5396s;
import p193W4.C5325a0;
import p193W4.C5398s1;
import p195W6.AbstractC5444k;
import p199X1.C5640w;
import p213Y6.AbstractC5779a;
import p244c1.C6454i;
import p244c1.InterfaceC6447b;
import p261e0.C6928a;
import p273f5.C7295r1;
import p279g2.C7428c;
import p290h4.C7575f;
import p300i5.C7933O;
import p300i5.C7968S;
import p300i5.C8130j;
import p302i7.C8382d;
import p320k5.C9181U7;
import p329l5.AbstractC9796X1;
import p329l5.AbstractC9901i3;
import p329l5.C9616D0;
import p329l5.C9812Z;
import p329l5.C9906j;
import p350o0.C10333c;
import p359p0.C10550z;

/* renamed from: S4.t1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4189t1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15691m;

    /* renamed from: n */
    public final /* synthetic */ boolean f15692n;

    /* renamed from: o */
    public final /* synthetic */ Object f15693o;

    /* renamed from: p */
    public final /* synthetic */ Object f15694p;

    public /* synthetic */ C4189t1(Activity activity, C3679c c3679c, boolean z8) {
        this.f15691m = 2;
        this.f15693o = activity;
        this.f15694p = c3679c;
        this.f15692n = z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2;
        AudioManager audioManager;
        AudioFocusRequest.Builder audioAttributes;
        AudioFocusRequest.Builder willPauseWhenDucked;
        AudioFocusRequest.Builder onAudioFocusChangeListener;
        String str;
        long j8;
        int i8 = 2;
        AudioFocusRequest audioFocusRequest = null;
        C0900B c0900b = C0900B.f3255a;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z8 = this.f15692n;
        int i9 = 1;
        Object obj3 = this.f15694p;
        Object obj4 = this.f15693o;
        switch (this.f15691m) {
            case 0:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                ArrayList arrayList = (ArrayList) obj4;
                interfaceC0425y.mo988c(arrayList.size(), new C0513u(new C2715b(12), 21, arrayList), new C1012Z(8, arrayList, false), new C6928a(new C3896h3(arrayList, this.f15692n, (InterfaceC5042c) obj3, arrayList, 3), true, -1091073711));
                return c0900b;
            case 1:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyColumn");
                AbstractC0203L.m501b(interfaceC0425y2, null, AbstractC5396s.f21957s, 3);
                AbstractC0203L.m501b(interfaceC0425y2, null, AbstractC5396s.f21958t, 3);
                if (z8) {
                    AbstractC0203L.m501b(interfaceC0425y2, null, AbstractC5396s.f21959u, 3);
                }
                List list = (List) obj4;
                if (!z8 && list.isEmpty()) {
                    AbstractC0203L.m501b(interfaceC0425y2, null, AbstractC5396s.f21960v, 3);
                }
                interfaceC0425y2.mo988c(list.size(), new C5000n1(new C5325a0(16), 5, list), new C4108S(15, list, false), new C6928a(new C5398s1(list, (InterfaceC5044e) obj3, objArr == true ? 1 : 0), true, -632812321));
                return c0900b;
            case 2:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                C3679c c3679c = (C3679c) obj3;
                Activity activity = (Activity) obj4;
                if (activity != null && !c3679c.m6847i() && !z8) {
                    activity.setRequestedOrientation(6);
                }
                return new C7933O(activity, c3679c, z8, objArr2 == true ? 1 : 0);
            case 3:
                C5089I c5089i = (C5089I) obj;
                AbstractC5444k.m9028h(c5089i, "$this$DisposableEffect");
                Context context = (Context) obj4;
                Object systemService = context.getSystemService("audio");
                if (systemService instanceof AudioManager) {
                    obj2 = obj3;
                    audioManager = (AudioManager) systemService;
                } else {
                    obj2 = obj3;
                    audioManager = null;
                }
                if (!z8 || audioManager == null) {
                    return new C8130j(i8);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj2;
                C7428c c7428c = new C7428c(1, interfaceC5122Z);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 26) {
                    audioAttributes = AbstractC4878a.m8048h().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
                    willPauseWhenDucked = audioAttributes.setWillPauseWhenDucked(false);
                    onAudioFocusChangeListener = willPauseWhenDucked.setOnAudioFocusChangeListener(c7428c);
                    audioFocusRequest = onAudioFocusChangeListener.build();
                }
                int requestAudioFocus = (i10 < 26 || audioFocusRequest == null) ? audioManager.requestAudioFocus(c7428c, 3, 1) : audioManager.requestAudioFocus(audioFocusRequest);
                C3057n0.f11008a.m5415e("EmbedWebView audio focus requested granted=" + (requestAudioFocus == 1));
                C5640w c5640w = new C5640w(i8, interfaceC5122Z);
                try {
                    context.registerReceiver(c5640w, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
                return new C7968S(c5089i, audioFocusRequest, audioManager, c7428c, context, c5640w);
            case 4:
                Object obj5 = ((C0914m) obj).f3271m;
                if (obj5 instanceof C0913l) {
                    Throwable m1988a = C0914m.m1988a(obj5);
                    if (m1988a == null || (str = AbstractC3656a.m6793R(m1988a, EnumC3170a.f11412e0, new Object[0], C1119A.f3913m).m5556e(null)) == null) {
                        str = AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null);
                    }
                } else {
                    str = (z8 && ((EnumC2932r) obj4).m5222b()) ? "Episode added to Frog Anime. The MP4 is written to Downloads once it finishes." : z8 ? "Downloading now. The MP4 is written to Downloads once it finishes." : "Episode added to Frog Anime downloads.";
                }
                Toast.makeText((Context) obj3, str, 1).show();
                return c0900b;
            case 5:
                InterfaceC0425y interfaceC0425y3 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y3, "$this$LazyRow");
                AbstractC0203L.m501b(interfaceC0425y3, null, AbstractC9796X1.f41563a, 3);
                List list2 = (List) obj4;
                C9181U7 c9181u7 = (C9181U7) obj3;
                interfaceC0425y3.mo988c(list2.size(), new C8382d(new C9906j(14), 3, list2), new C7295r1(10, list2, false), new C6928a(new C9812Z(list2, c9181u7, i9), true, -632812321));
                if (z8) {
                    AbstractC0203L.m501b(interfaceC0425y3, null, new C6928a(new C9616D0(i9, c9181u7), true, 1415043854), 3);
                }
                AbstractC0203L.m501b(interfaceC0425y3, null, new C6928a(new C9616D0(i8, c9181u7), true, 1311532978), 3);
                return c0900b;
            case 6:
                AbstractC5444k.m9028h((InterfaceC6447b) obj, "$this$absoluteOffset");
                if (z8) {
                    C10550z c10550z = AbstractC9901i3.f42206a;
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj4;
                    j8 = AbstractC3489c.m6465j(AbstractC5779a.m9570M(C10333c.m16533f(((C10333c) interfaceC5122Z2.getValue()).f44133a)), AbstractC5779a.m9570M(C10333c.m16534g(((C10333c) interfaceC5122Z2.getValue()).f44133a)));
                } else {
                    j8 = ((C6454i) ((InterfaceC5113U0) obj3).getValue()).f25992a;
                }
                return new C6454i(j8);
            default:
                AbstractC5444k.m9028h((C7575f) obj, "it");
                Boolean bool = Boolean.TRUE;
                ((InterfaceC5122Z) obj4).setValue(bool);
                if (!z8) {
                    ((InterfaceC5042c) obj3).mo350c(bool);
                }
                return c0900b;
        }
    }

    public /* synthetic */ C4189t1(Object obj, boolean z8, Object obj2, int i8) {
        this.f15691m = i8;
        this.f15693o = obj;
        this.f15692n = z8;
        this.f15694p = obj2;
    }

    public /* synthetic */ C4189t1(boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z) {
        this.f15691m = 7;
        this.f15692n = z8;
        this.f15694p = interfaceC5042c;
        this.f15693o = interfaceC5122Z;
    }

    public /* synthetic */ C4189t1(boolean z8, Object obj, Object obj2, int i8) {
        this.f15691m = i8;
        this.f15692n = z8;
        this.f15693o = obj;
        this.f15694p = obj2;
    }
}
