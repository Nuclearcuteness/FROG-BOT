package com.frogmode.skeleton;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import p015B6.C0374l;
import p041E6.C0916o;
import p050F6.C1134c;
import p119N6.C3208b;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p251d.AbstractActivityC6803m;
import p251d.AbstractC6805o;
import p251d.C6789M;
import p260e.AbstractC6919g;
import p261e0.C6928a;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p297i2.AbstractC7771u;
import p320k5.AbstractC9037E6;
import p320k5.C9002A7;
import p320k5.C9074I7;
import p320k5.C9181U7;
import p320k5.C9397r4;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;
import p325l1.AbstractC9563k;
import p329l5.AbstractC9988s0;
import p349o.AbstractC10303E;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class MainActivity extends AbstractActivityC6803m {

    /* renamed from: H */
    public static final /* synthetic */ int f26602H = 0;

    /* renamed from: G */
    public final C0916o f26603G = AbstractC12295c.m19507B(new C0374l(22, this));

    /* renamed from: l */
    public final void m11599l(Intent intent) {
        Object obj;
        String str = null;
        if (AbstractC5444k.m9023c(intent != null ? intent.getAction() : null, "com.frogmode.skeleton.OPEN_LISTENING")) {
            C3208b c3208b = EnumC9062H4.f37936A;
            C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
            while (true) {
                if (!m16464r.hasNext()) {
                    obj = null;
                    break;
                }
                obj = m16464r.next();
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj;
                if (enumC9062H4.m15199b()) {
                    if (enumC9062H4.f37946m == intent.getIntExtra("head", 0)) {
                        break;
                    }
                }
            }
            EnumC9062H4 enumC9062H42 = (EnumC9062H4) obj;
            if (enumC9062H42 == null) {
                return;
            }
            C0916o c0916o = this.f26603G;
            if (((C9402s0) c0916o.getValue()).m15638h(enumC9062H42)) {
                int intExtra = intent.getIntExtra("item", 0);
                C9181U7 m15643m = ((C9402s0) c0916o.getValue()).m15643m(enumC9062H42);
                String stringExtra = intent.getStringExtra("offlineKey");
                if (stringExtra != null) {
                    C11862s c11862s = AbstractC9037E6.f37813a;
                    if (((C7047n) AbstractC9037E6.f37816d.getValue()).m12325e(stringExtra)) {
                        if (AbstractC7056w.m12391I0(stringExtra, "m" + enumC9062H42.f37946m + "-i" + intExtra + "-e", false)) {
                            str = stringExtra;
                        }
                    }
                }
                if (str == null && m15643m.f38640b.m15345m(intExtra) == null) {
                    return;
                }
                ((C9402s0) c0916o.getValue()).m15644n(enumC9062H42);
                m15643m.m15318o(str == null ? new C9002A7(intExtra) : new C9074I7(str));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x003e, code lost:
    
        r2 = r11.getMode();
     */
    @Override // p251d.AbstractActivityC6803m, p307j1.AbstractActivityC8895g, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        Display.Mode mode;
        Display.Mode[] supportedModes;
        float refreshRate;
        float refreshRate2;
        Object obj;
        float refreshRate3;
        float refreshRate4;
        int modeId;
        int physicalWidth;
        int physicalWidth2;
        int physicalHeight;
        int physicalHeight2;
        int i8 = 0;
        AbstractC6805o.m12134a(this, new C6789M(), new C6789M());
        super.onCreate(bundle);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 23 && (getResources().getConfiguration().uiMode & 15) != 4) {
            Display display = i9 >= 30 ? getDisplay() : getWindowManager().getDefaultDisplay();
            if (display != null && mode != null) {
                supportedModes = display.getSupportedModes();
                AbstractC5444k.m9027g(supportedModes, "getSupportedModes(...)");
                ArrayList arrayList = new ArrayList();
                for (Display.Mode mode2 : supportedModes) {
                    Display.Mode m13411o = AbstractC7771u.m13411o(mode2);
                    physicalWidth = m13411o.getPhysicalWidth();
                    physicalWidth2 = mode.getPhysicalWidth();
                    if (physicalWidth == physicalWidth2) {
                        physicalHeight = m13411o.getPhysicalHeight();
                        physicalHeight2 = mode.getPhysicalHeight();
                        if (physicalHeight == physicalHeight2) {
                            arrayList.add(mode2);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        refreshRate = AbstractC7771u.m13411o(next).getRefreshRate();
                        do {
                            Object next2 = it.next();
                            refreshRate2 = AbstractC7771u.m13411o(next2).getRefreshRate();
                            if (Float.compare(refreshRate, refreshRate2) < 0) {
                                next = next2;
                                refreshRate = refreshRate2;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                Display.Mode m13411o2 = AbstractC7771u.m13411o(obj);
                if (m13411o2 != null) {
                    refreshRate3 = m13411o2.getRefreshRate();
                    refreshRate4 = mode.getRefreshRate();
                    if (refreshRate3 > refreshRate4 + 1.0f) {
                        Window window = getWindow();
                        WindowManager.LayoutParams attributes = getWindow().getAttributes();
                        modeId = m13411o2.getModeId();
                        attributes.preferredDisplayModeId = modeId;
                        window.setAttributes(attributes);
                    }
                }
            }
        }
        Typeface typeface = AbstractC9988s0.f42757a;
        try {
            Typeface m15861b = AbstractC9563k.m15861b(this, R.font.chakra_700);
            if (m15861b != null) {
                AbstractC9988s0.f42757a = m15861b;
            }
            Typeface m15861b2 = AbstractC9563k.m15861b(this, R.font.sharetech_400);
            if (m15861b2 != null) {
                AbstractC9988s0.f42758b = m15861b2;
            }
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        AbstractC6919g.m12215a(this, new C6928a(new C9397r4((C9402s0) this.f26603G.getValue(), i8), true, -385576047));
        m11599l(getIntent());
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC5444k.m9028h(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        m11599l(intent);
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i8) {
        super.onTrimMemory(i8);
        if (i8 >= 20) {
            Typeface typeface = AbstractC9988s0.f42757a;
            AbstractC9988s0.f42760d.evictAll();
        }
    }
}
