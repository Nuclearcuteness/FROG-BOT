package p134P5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.Looper;
import com.frogmode.skeleton.R;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p003A2.C0039H;
import p003A2.C0047P;
import p003A2.C0091r;
import p003A2.C0097u;
import p029D2.C0564e;
import p029D2.C0571l;
import p029D2.C0572m;
import p029D2.C0580u;
import p029D2.InterfaceC0556B;
import p037E2.C0723e;
import p064H2.C1426f;
import p072I2.C1741m;
import p091K4.C2385c7;
import p125O4.C3436q2;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4676a0;
import p172U1.C4700m0;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5614D;
import p248c5.AbstractC6537b;
import p265e6.C7032a;
import p279g2.C7402D;
import p279g2.C7430d;
import p279g2.C7444k;
import p279g2.C7456q;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p320k5.C9091K6;
import p334m1.AbstractC10109a;
import p335m2.C10127h;
import p358p.AbstractC10413R0;
import p358p.C10404M0;
import p358p.C10479t;
import p373q5.C10711h;
import p373q5.C10714k;
import p396t3.C11094m1;
import p396t3.C11106q1;
import p396t3.C11115t1;
import p396t3.C11118u1;
import p396t3.RunnableC11039R0;
import p411v3.C11477M;
import p411v3.C11490a;
import p411v3.C11501f0;
import p411v3.C11522q;
import p411v3.C11534z;
import p411v3.InterfaceC11492b;
import p411v3.InterfaceC11494c;
import p411v3.InterfaceC11496d;

/* renamed from: P5.c */
/* loaded from: classes3.dex */
public final class C3540c implements InterfaceC11492b {

    /* renamed from: m */
    public Object f12843m;

    /* renamed from: n */
    public Object f12844n;

    /* renamed from: o */
    public Object f12845o;

    /* renamed from: p */
    public Object f12846p;

    /* renamed from: q */
    public Object f12847q;

    /* renamed from: r */
    public Object f12848r;

    public /* synthetic */ C3540c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f12843m = obj;
        this.f12844n = obj2;
        this.f12845o = obj3;
        this.f12846p = obj4;
        this.f12847q = obj5;
        this.f12848r = obj6;
    }

    /* renamed from: c */
    public static boolean m6516c(int[] iArr, int i8) {
        for (int i9 : iArr) {
            if (i9 == i8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static ColorStateList m6517e(Context context, int i8) {
        int m16694c = AbstractC10413R0.m16694c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{AbstractC10413R0.f44379b, AbstractC10413R0.f44381d, AbstractC10413R0.f44380c, AbstractC10413R0.f44383f}, new int[]{AbstractC10413R0.m16693b(context, R.attr.colorButtonNormal), AbstractC10109a.m16167f(m16694c, i8), AbstractC10109a.m16167f(m16694c, i8), i8});
    }

    /* renamed from: f */
    public static C0039H m6518f(C7402D c7402d, AbstractC8318Q abstractC8318Q, C0039H c0039h, C4700m0 c4700m0) {
        AbstractC4706p0 mo5733r0 = c7402d.mo5733r0();
        int mo5679Q = c7402d.mo5679Q();
        Object mo39l = mo5733r0.m7797p() ? null : mo5733r0.mo39l(mo5679Q);
        int m7780b = (c7402d.mo5732r() || mo5733r0.m7797p()) ? -1 : mo5733r0.mo38f(mo5679Q, c4700m0, false).m7780b(AbstractC5617G.m9277V(c7402d.mo5670L0()) - c4700m0.f18399e);
        for (int i8 = 0; i8 < abstractC8318Q.size(); i8++) {
            C0039H c0039h2 = (C0039H) abstractC8318Q.get(i8);
            if (m6520i(c0039h2, mo39l, c7402d.mo5732r(), c7402d.mo5697Z(), c7402d.mo5713h0(), m7780b)) {
                return c0039h2;
            }
        }
        if (abstractC8318Q.isEmpty() && c0039h != null && m6520i(c0039h, mo39l, c7402d.mo5732r(), c7402d.mo5697Z(), c7402d.mo5713h0(), m7780b)) {
            return c0039h;
        }
        return null;
    }

    /* renamed from: g */
    public static LayerDrawable m6519g(C10404M0 c10404m0, Context context, int i8) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i8);
        Drawable m16683f = c10404m0.m16683f(context, R.drawable.abc_star_black_48dp);
        Drawable m16683f2 = c10404m0.m16683f(context, R.drawable.abc_star_half_black_48dp);
        if ((m16683f instanceof BitmapDrawable) && m16683f.getIntrinsicWidth() == dimensionPixelSize && m16683f.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) m16683f;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            m16683f.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            m16683f.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((m16683f2 instanceof BitmapDrawable) && m16683f2.getIntrinsicWidth() == dimensionPixelSize && m16683f2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) m16683f2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            m16683f2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            m16683f2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    /* renamed from: i */
    public static boolean m6520i(C0039H c0039h, Object obj, boolean z8, int i8, int i9, int i10) {
        if (!c0039h.f77a.equals(obj)) {
            return false;
        }
        int i11 = c0039h.f78b;
        if (z8 && i11 == i8 && c0039h.f79c == i9) {
            return true;
        }
        return !z8 && i11 == -1 && c0039h.f81e == i10;
    }

    /* renamed from: k */
    public static void m6521k(Drawable drawable, int i8, PorterDuff.Mode mode) {
        PorterDuffColorFilter m16677h;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C10479t.f44557b;
        }
        PorterDuff.Mode mode2 = C10479t.f44557b;
        synchronized (C10479t.class) {
            m16677h = C10404M0.m16677h(i8, mode);
        }
        mutate.setColorFilter(m16677h);
    }

    /* renamed from: a */
    public void m6522a(String str, String str2) {
        HashMap hashMap = (HashMap) this.f12847q;
        if (hashMap == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap.put(str, str2);
    }

    /* renamed from: b */
    public void m6523b(C0047P c0047p, C0039H c0039h, AbstractC4706p0 abstractC4706p0) {
        if (c0039h == null) {
            return;
        }
        if (abstractC4706p0.mo37b(c0039h.f77a) != -1) {
            c0047p.mo96C(c0039h, abstractC4706p0);
            return;
        }
        AbstractC4706p0 abstractC4706p02 = (AbstractC4706p0) ((AbstractC8321U) this.f12845o).get(c0039h);
        if (abstractC4706p02 != null) {
            c0047p.mo96C(c0039h, abstractC4706p02);
        }
    }

    /* renamed from: d */
    public C10711h m6524d() {
        String str = ((String) this.f12845o) == null ? " transportName" : "";
        if (((C10714k) this.f12843m) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f12844n) == null) {
            str = AbstractC5147m.m8442m(str, " eventMillis");
        }
        if (((Long) this.f12846p) == null) {
            str = AbstractC5147m.m8442m(str, " uptimeMillis");
        }
        if (((HashMap) this.f12847q) == null) {
            str = AbstractC5147m.m8442m(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new C10711h((String) this.f12845o, (Integer) this.f12848r, (C10714k) this.f12843m, ((Long) this.f12844n).longValue(), ((Long) this.f12846p).longValue(), (HashMap) this.f12847q);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    /* renamed from: h */
    public ColorStateList m6525h(Context context, int i8) {
        if (i8 == R.drawable.abc_edit_text_material) {
            return AbstractC6537b.m11484C(context, R.color.abc_tint_edittext);
        }
        if (i8 == R.drawable.abc_switch_track_mtrl_alpha) {
            return AbstractC6537b.m11484C(context, R.color.abc_tint_switch_track);
        }
        if (i8 != R.drawable.abc_switch_thumb_material) {
            if (i8 == R.drawable.abc_btn_default_mtrl_shape) {
                return m6517e(context, AbstractC10413R0.m16694c(context, R.attr.colorButtonNormal));
            }
            if (i8 == R.drawable.abc_btn_borderless_material) {
                return m6517e(context, 0);
            }
            if (i8 == R.drawable.abc_btn_colored_material) {
                return m6517e(context, AbstractC10413R0.m16694c(context, R.attr.colorAccent));
            }
            if (i8 == R.drawable.abc_spinner_mtrl_am_alpha || i8 == R.drawable.abc_spinner_textfield_background_material) {
                return AbstractC6537b.m11484C(context, R.color.abc_tint_spinner);
            }
            if (m6516c((int[]) this.f12844n, i8)) {
                return AbstractC10413R0.m16695d(context, R.attr.colorControlNormal);
            }
            if (m6516c((int[]) this.f12847q, i8)) {
                return AbstractC6537b.m11484C(context, R.color.abc_tint_default);
            }
            if (m6516c((int[]) this.f12848r, i8)) {
                return AbstractC6537b.m11484C(context, R.color.abc_tint_btn_checkable);
            }
            if (i8 == R.drawable.abc_seekbar_thumb_material) {
                return AbstractC6537b.m11484C(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList m16695d = AbstractC10413R0.m16695d(context, R.attr.colorSwitchThumbNormal);
        if (m16695d == null || !m16695d.isStateful()) {
            iArr[0] = AbstractC10413R0.f44379b;
            iArr2[0] = AbstractC10413R0.m16693b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = AbstractC10413R0.f44382e;
            iArr2[1] = AbstractC10413R0.m16694c(context, R.attr.colorControlActivated);
            iArr[2] = AbstractC10413R0.f44383f;
            iArr2[2] = AbstractC10413R0.m16694c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = AbstractC10413R0.f44379b;
            iArr[0] = iArr3;
            iArr2[0] = m16695d.getColorForState(iArr3, 0);
            iArr[1] = AbstractC10413R0.f44382e;
            iArr2[1] = AbstractC10413R0.m16694c(context, R.attr.colorControlActivated);
            iArr[2] = AbstractC10413R0.f44383f;
            iArr2[2] = m16695d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* renamed from: j */
    public synchronized void m6526j(C11501f0 c11501f0) {
        try {
            AbstractC3489c.m6426F(((AtomicInteger) this.f12847q).getAndDecrement() > 0);
            C1426f m18753a = ((C11501f0) this.f12848r).m18753a();
            if (!Objects.equals(c11501f0.f48873b, ((C11501f0) this.f12846p).f48873b)) {
                m18753a.m3128u(c11501f0.f48873b);
            }
            if (!Objects.equals(c11501f0.f48874c, ((C11501f0) this.f12846p).f48874c)) {
                m18753a.m3129v(c11501f0.f48874c);
            }
            int i8 = c11501f0.f48872a;
            C11501f0 c11501f02 = (C11501f0) this.f12846p;
            if (i8 != c11501f02.f48872a) {
                m18753a.f4955b = i8;
            }
            int i9 = c11501f0.f48875d;
            if (i9 != c11501f02.f48875d) {
                m18753a.f4956c = i9;
            }
            C11501f0 m3110b = m18753a.m3110b();
            this.f12848r = m3110b;
            if (((AtomicInteger) this.f12847q).get() == 0 && !((C11501f0) this.f12846p).equals((C11501f0) this.f12848r)) {
                ((C5614D) this.f12845o).m9245f(new RunnableC11039R0(this, 4, m3110b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: l */
    public void m6527l(AbstractC4706p0 abstractC4706p0) {
        C0047P c0047p = new C0047P(4, 11);
        if (((AbstractC8318Q) this.f12844n).isEmpty()) {
            m6523b(c0047p, (C0039H) this.f12847q, abstractC4706p0);
            if (!Objects.equals((C0039H) this.f12848r, (C0039H) this.f12847q)) {
                m6523b(c0047p, (C0039H) this.f12848r, abstractC4706p0);
            }
            if (!Objects.equals((C0039H) this.f12846p, (C0039H) this.f12847q) && !Objects.equals((C0039H) this.f12846p, (C0039H) this.f12848r)) {
                m6523b(c0047p, (C0039H) this.f12846p, abstractC4706p0);
            }
        } else {
            for (int i8 = 0; i8 < ((AbstractC8318Q) this.f12844n).size(); i8++) {
                m6523b(c0047p, (C0039H) ((AbstractC8318Q) this.f12844n).get(i8), abstractC4706p0);
            }
            if (!((AbstractC8318Q) this.f12844n).contains((C0039H) this.f12846p)) {
                m6523b(c0047p, (C0039H) this.f12846p, abstractC4706p0);
            }
        }
        this.f12845o = c0047p.mo106c();
    }

    @Override // p411v3.InterfaceC11492b
    /* renamed from: u */
    public InterfaceC11496d mo322u(C11534z c11534z, Looper looper, InterfaceC11494c interfaceC11494c, C11490a c11490a) {
        C0097u c0097u = (C0097u) this.f12846p;
        if (c0097u == null) {
            C1741m c1741m = new C1741m();
            c11534z.getClass();
            c0097u = new C0097u((Context) this.f12843m, c1741m);
        }
        InterfaceC0556B interfaceC0556B = (C9091K6) this.f12847q;
        if (interfaceC0556B == null) {
            C0571l c0571l = new C0571l();
            c0571l.f18593C = true;
            c0571l.f2013J = false;
            interfaceC0556B = new C0564e(new C0572m(c0571l));
        }
        int i8 = c11490a.f48823a;
        LogSessionId logSessionId = (LogSessionId) this.f12848r;
        Context context = (Context) this.f12843m;
        C11522q c11522q = (C11522q) this.f12844n;
        C5612B c5612b = (C5612B) this.f12845o;
        C2385c7 c2385c7 = new C2385c7();
        c2385c7.f8648n = context;
        c2385c7.f8649o = c11534z;
        C10127h c10127h = new C10127h(15, c11522q);
        c2385c7.f8650p = c10127h;
        C0580u mo1372b = interfaceC0556B.mo1372b(context);
        C7444k.m12940k(100, 0, "bufferForPlaybackMs", "0");
        C7444k.m12940k(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
        C7444k.m12940k(50000, 100, "minBufferMs", "bufferForPlaybackMs");
        C7444k.m12940k(50000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        C7444k.m12940k(50000, 50000, "maxBufferMs", "minBufferMs");
        C7444k c7444k = new C7444k(new C0723e(), 50000, 50000, 100, 200, -1);
        C7456q c7456q = new C7456q(context, new C0091r(1, new C11477M(c11534z.f49112b, c11534z.f49113c, c10127h, i8, interfaceC11494c, logSessionId)), new C7430d(context, 2));
        c7456q.m12965c(c0097u);
        c7456q.m12969g(mo1372b);
        c7456q.m12964b(c7444k);
        AbstractC3489c.m6426F(!c7456q.f30736y);
        looper.getClass();
        c7456q.f30720i = looper;
        AbstractC3489c.m6426F(!c7456q.f30736y);
        c7456q.f30735x = false;
        if (AbstractC5147m.m8426E(c11522q)) {
            c11522q.getClass();
            AbstractC3489c.m6426F(!c7456q.f30736y);
        }
        if (c5612b != C5612B.f22435a) {
            AbstractC3489c.m6426F(!c7456q.f30736y);
            c7456q.f30713b = c5612b;
        }
        C7402D m12963a = c7456q.m12963a();
        c2385c7.f8651q = m12963a;
        m12963a.f30393z.m9382a(new C3436q2(c2385c7, interfaceC11494c));
        c2385c7.f8647m = 0;
        return c2385c7;
    }

    public C3540c(Set set, String str, String str2) {
        C7032a c7032a = C7032a.f28350b;
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f12843m = unmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f12845o = str;
        this.f12846p = str2;
        this.f12847q = c7032a;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f12844n = Collections.unmodifiableSet(hashSet);
    }

    public C3540c(int i8) {
        switch (i8) {
            case 5:
                this.f12843m = C11094m1.f47167F.m18311l(C11106q1.f47272g);
                this.f12844n = C11115t1.f47314b;
                this.f12845o = C4676a0.f18285b;
                this.f12846p = C8354n0.f35980q;
                this.f12847q = Bundle.EMPTY;
                this.f12848r = null;
                break;
            default:
                this.f12843m = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
                this.f12844n = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.f12845o = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
                this.f12846p = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
                this.f12847q = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.f12848r = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    public C3540c(C11094m1 c11094m1, C11115t1 c11115t1, C4676a0 c4676a0, AbstractC8318Q abstractC8318Q, Bundle bundle, C11118u1 c11118u1) {
        this.f12843m = c11094m1;
        this.f12844n = c11115t1;
        this.f12845o = c4676a0;
        this.f12846p = abstractC8318Q;
        this.f12847q = bundle == null ? Bundle.EMPTY : bundle;
        this.f12848r = c11118u1;
    }
}
