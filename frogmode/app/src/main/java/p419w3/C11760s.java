package p419w3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.frogmode.skeleton.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p003A2.C0070g0;
import p038E3.AbstractC0797z;
import p129P.AbstractC3489c;
import p141Q4.ViewOnClickListenerC3667H;
import p172U1.AbstractC4663N;
import p172U1.AbstractC4706p0;
import p172U1.C4673Y;
import p172U1.C4675a;
import p172U1.C4677b;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p172U1.C4711s;
import p172U1.C4718v0;
import p172U1.C4720w0;
import p172U1.C4722x0;
import p172U1.InterfaceC4684e0;
import p186V6.InterfaceC5040a;
import p199X1.AbstractC5617G;
import p300i5.ViewOnLayoutChangeListenerC8045a4;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p325l1.AbstractC9563k;
import p335m2.RunnableC10124e;
import p411v3.AbstractSurfaceHolderCallbackC11514m;

/* renamed from: w3.s */
/* loaded from: classes3.dex */
public final class C11760s extends FrameLayout {

    /* renamed from: T0 */
    public static final float[] f49773T0;

    /* renamed from: A */
    public final C11748g f49774A;

    /* renamed from: A0 */
    public final String f49775A0;

    /* renamed from: B */
    public final C11747f f49776B;

    /* renamed from: B0 */
    public InterfaceC4684e0 f49777B0;

    /* renamed from: C */
    public final PopupWindow f49778C;

    /* renamed from: C0 */
    public InterfaceC11750i f49779C0;

    /* renamed from: D */
    public final int f49780D;

    /* renamed from: D0 */
    public boolean f49781D0;

    /* renamed from: E */
    public final ImageView f49782E;

    /* renamed from: E0 */
    public boolean f49783E0;

    /* renamed from: F */
    public final ImageView f49784F;

    /* renamed from: F0 */
    public boolean f49785F0;

    /* renamed from: G */
    public final ImageView f49786G;

    /* renamed from: G0 */
    public boolean f49787G0;

    /* renamed from: H */
    public final View f49788H;

    /* renamed from: H0 */
    public boolean f49789H0;

    /* renamed from: I */
    public final View f49790I;

    /* renamed from: I0 */
    public boolean f49791I0;

    /* renamed from: J */
    public final TextView f49792J;

    /* renamed from: J0 */
    public int f49793J0;

    /* renamed from: K */
    public final TextView f49794K;

    /* renamed from: K0 */
    public boolean f49795K0;

    /* renamed from: L */
    public final ImageView f49796L;

    /* renamed from: L0 */
    public int f49797L0;

    /* renamed from: M */
    public final ImageView f49798M;

    /* renamed from: M0 */
    public int f49799M0;

    /* renamed from: N */
    public final ImageView f49800N;

    /* renamed from: N0 */
    public long[] f49801N0;

    /* renamed from: O */
    public final ImageView f49802O;

    /* renamed from: O0 */
    public boolean[] f49803O0;

    /* renamed from: P */
    public final ImageView f49804P;

    /* renamed from: P0 */
    public final long[] f49805P0;

    /* renamed from: Q */
    public final ImageView f49806Q;

    /* renamed from: Q0 */
    public final boolean[] f49807Q0;

    /* renamed from: R */
    public final View f49808R;

    /* renamed from: R0 */
    public long f49809R0;

    /* renamed from: S */
    public final View f49810S;

    /* renamed from: S0 */
    public boolean f49811S0;

    /* renamed from: T */
    public final View f49812T;

    /* renamed from: U */
    public final TextView f49813U;

    /* renamed from: V */
    public final TextView f49814V;

    /* renamed from: W */
    public final InterfaceC11736K f49815W;

    /* renamed from: a0 */
    public final StringBuilder f49816a0;

    /* renamed from: b0 */
    public final Formatter f49817b0;

    /* renamed from: c0 */
    public final C4700m0 f49818c0;

    /* renamed from: d0 */
    public final C4704o0 f49819d0;

    /* renamed from: e0 */
    public final RunnableC10124e f49820e0;

    /* renamed from: f0 */
    public final Drawable f49821f0;

    /* renamed from: g0 */
    public final Drawable f49822g0;

    /* renamed from: h0 */
    public final Drawable f49823h0;

    /* renamed from: i0 */
    public final Drawable f49824i0;

    /* renamed from: j0 */
    public final Drawable f49825j0;

    /* renamed from: k0 */
    public final String f49826k0;

    /* renamed from: l0 */
    public final String f49827l0;

    /* renamed from: m */
    public final C11765x f49828m;

    /* renamed from: m0 */
    public final String f49829m0;

    /* renamed from: n */
    public final Resources f49830n;

    /* renamed from: n0 */
    public final Drawable f49831n0;

    /* renamed from: o */
    public final ViewOnClickListenerC11749h f49832o;

    /* renamed from: o0 */
    public final Drawable f49833o0;

    /* renamed from: p */
    public final Class f49834p;

    /* renamed from: p0 */
    public final float f49835p0;

    /* renamed from: q */
    public final Method f49836q;

    /* renamed from: q0 */
    public final float f49837q0;

    /* renamed from: r */
    public final Method f49838r;

    /* renamed from: r0 */
    public final String f49839r0;

    /* renamed from: s */
    public final Class f49840s;

    /* renamed from: s0 */
    public final String f49841s0;

    /* renamed from: t */
    public final Method f49842t;

    /* renamed from: t0 */
    public final Drawable f49843t0;

    /* renamed from: u */
    public final Method f49844u;

    /* renamed from: u0 */
    public final Drawable f49845u0;

    /* renamed from: v */
    public final CopyOnWriteArrayList f49846v;

    /* renamed from: v0 */
    public final String f49847v0;

    /* renamed from: w */
    public final RecyclerView f49848w;

    /* renamed from: w0 */
    public final String f49849w0;

    /* renamed from: x */
    public final C11755n f49850x;

    /* renamed from: x0 */
    public final Drawable f49851x0;

    /* renamed from: y */
    public final C11752k f49852y;

    /* renamed from: y0 */
    public final Drawable f49853y0;

    /* renamed from: z */
    public final C11748g f49854z;

    /* renamed from: z0 */
    public final String f49855z0;

    static {
        AbstractC4663N.m7716a("media3.ui");
        f49773T0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't wrap try/catch for region: R(55:0|1|2|(2:3|4)|(2:6|7)|8|9|10|11|12|14|15|16|(1:18)|19|(1:21)|22|(1:24)|25|(1:27)|28|(1:30)|31|(1:33)|34|(1:36)(1:(1:86)(1:87))|37|(1:39)|40|(1:42)|43|(1:45)|46|(1:48)|49|(1:51)(1:(1:83)(1:84))|52|(1:54)|55|(1:57)(1:(1:80)(1:81))|58|(1:60)|61|(1:63)|64|(1:66)|67|(1:69)|70|(1:72)|73|(1:75)|76|77|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00a6, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00a0, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00a3, code lost:
    
        r4 = null;
        r9 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014e  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C11760s(Context context) {
        super(context, null, 0);
        Method method;
        Method method2;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        View findViewById;
        View findViewById2;
        View findViewById3;
        InterfaceC11736K interfaceC11736K;
        InterfaceC11736K interfaceC11736K2;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        ImageView imageView7;
        View view;
        ImageView imageView8;
        View view2;
        ImageView imageView9;
        ImageView imageView10;
        ImageView imageView11;
        int i8 = 2;
        Class<?> cls = Boolean.TYPE;
        this.f49787G0 = true;
        this.f49793J0 = 5000;
        this.f49799M0 = 0;
        this.f49797L0 = 200;
        LayoutInflater.from(context).inflate(R.layout.exo_player_control_view, this);
        setDescendantFocusability(262144);
        this.f49832o = new ViewOnClickListenerC11749h(this);
        this.f49846v = new CopyOnWriteArrayList();
        this.f49818c0 = new C4700m0();
        this.f49819d0 = new C4704o0();
        StringBuilder sb = new StringBuilder();
        this.f49816a0 = sb;
        this.f49817b0 = new Formatter(sb, Locale.getDefault());
        this.f49801N0 = new long[0];
        this.f49803O0 = new boolean[0];
        this.f49805P0 = new long[0];
        this.f49807Q0 = new boolean[0];
        this.f49820e0 = new RunnableC10124e(15, this);
        try {
            method = ExoPlayer.class.getMethod("setScrubbingModeEnabled", cls);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
        }
        try {
            method2 = ExoPlayer.class.getMethod("isScrubbingModeEnabled", null);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
            method2 = null;
            this.f49834p = ExoPlayer.class;
            this.f49836q = method;
            this.f49838r = method2;
            Class<AbstractSurfaceHolderCallbackC11514m> cls2 = AbstractSurfaceHolderCallbackC11514m.class;
            int i9 = AbstractSurfaceHolderCallbackC11514m.f48977o;
            Method method3 = cls2.getMethod("setScrubbingModeEnabled", cls);
            Method method4 = cls2.getMethod("isScrubbingModeEnabled", null);
            this.f49840s = cls2;
            this.f49842t = method3;
            this.f49844u = method4;
            this.f49813U = (TextView) findViewById(R.id.exo_duration);
            this.f49814V = (TextView) findViewById(R.id.exo_position);
            imageView = (ImageView) findViewById(R.id.exo_subtitle);
            this.f49802O = imageView;
            if (imageView != null) {
            }
            imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
            this.f49804P = imageView2;
            ViewOnClickListenerC3667H viewOnClickListenerC3667H = new ViewOnClickListenerC3667H(i8, this);
            if (imageView2 != null) {
            }
            imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
            this.f49806Q = imageView3;
            ViewOnClickListenerC3667H viewOnClickListenerC3667H2 = new ViewOnClickListenerC3667H(i8, this);
            if (imageView3 != null) {
            }
            findViewById = findViewById(R.id.exo_settings);
            this.f49808R = findViewById;
            if (findViewById != null) {
            }
            findViewById2 = findViewById(R.id.exo_playback_speed);
            this.f49810S = findViewById2;
            if (findViewById2 != null) {
            }
            findViewById3 = findViewById(R.id.exo_audio_track);
            this.f49812T = findViewById3;
            if (findViewById3 != null) {
            }
            interfaceC11736K = (InterfaceC11736K) findViewById(R.id.exo_progress);
            View findViewById4 = findViewById(R.id.exo_progress_placeholder);
            if (interfaceC11736K != null) {
            }
            interfaceC11736K2 = this.f49815W;
            if (interfaceC11736K2 != null) {
            }
            Resources resources = context.getResources();
            this.f49830n = resources;
            imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
            this.f49786G = imageView4;
            if (imageView4 != null) {
            }
            imageView5 = (ImageView) findViewById(R.id.exo_prev);
            this.f49782E = imageView5;
            if (imageView5 != null) {
            }
            imageView6 = (ImageView) findViewById(R.id.exo_next);
            this.f49784F = imageView6;
            if (imageView6 != null) {
            }
            Typeface m15861b = AbstractC9563k.m15861b(context, R.font.roboto_medium_numbers);
            imageView7 = (ImageView) findViewById(R.id.exo_rew);
            TextView textView = (TextView) findViewById(R.id.exo_rew_with_amount);
            if (imageView7 != null) {
            }
            view = this.f49790I;
            if (view != null) {
            }
            imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
            TextView textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
            if (imageView8 != null) {
            }
            view2 = this.f49788H;
            if (view2 != null) {
            }
            imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
            this.f49796L = imageView9;
            if (imageView9 != null) {
            }
            imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
            this.f49798M = imageView10;
            if (imageView10 != null) {
            }
            this.f49835p0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
            this.f49837q0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
            imageView11 = (ImageView) findViewById(R.id.exo_vr);
            this.f49800N = imageView11;
            if (imageView11 != null) {
            }
            C11765x c11765x = new C11765x(this);
            this.f49828m = c11765x;
            c11765x.f49867C = true;
            C11755n c11755n = new C11755n(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
            this.f49850x = c11755n;
            this.f49780D = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
            RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
            this.f49848w = recyclerView;
            recyclerView.setAdapter(c11755n);
            getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager());
            PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
            this.f49778C = popupWindow;
            if (Build.VERSION.SDK_INT < 23) {
            }
            popupWindow.setOnDismissListener(this.f49832o);
            this.f49811S0 = true;
            this.f49776B = new C11747f(getResources());
            this.f49843t0 = resources.getDrawable(R.drawable.exo_styled_controls_subtitle_on, context.getTheme());
            this.f49845u0 = resources.getDrawable(R.drawable.exo_styled_controls_subtitle_off, context.getTheme());
            this.f49847v0 = resources.getString(R.string.exo_controls_cc_enabled_description);
            this.f49849w0 = resources.getString(R.string.exo_controls_cc_disabled_description);
            this.f49854z = new C11748g(this, 1);
            this.f49774A = new C11748g(this, 0);
            this.f49852y = new C11752k(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f49773T0);
            this.f49821f0 = resources.getDrawable(R.drawable.exo_styled_controls_play, context.getTheme());
            this.f49822g0 = resources.getDrawable(R.drawable.exo_styled_controls_pause, context.getTheme());
            this.f49851x0 = resources.getDrawable(R.drawable.exo_styled_controls_fullscreen_exit, context.getTheme());
            this.f49853y0 = resources.getDrawable(R.drawable.exo_styled_controls_fullscreen_enter, context.getTheme());
            this.f49823h0 = resources.getDrawable(R.drawable.exo_styled_controls_repeat_off, context.getTheme());
            this.f49824i0 = resources.getDrawable(R.drawable.exo_styled_controls_repeat_one, context.getTheme());
            this.f49825j0 = resources.getDrawable(R.drawable.exo_styled_controls_repeat_all, context.getTheme());
            this.f49831n0 = resources.getDrawable(R.drawable.exo_styled_controls_shuffle_on, context.getTheme());
            this.f49833o0 = resources.getDrawable(R.drawable.exo_styled_controls_shuffle_off, context.getTheme());
            this.f49855z0 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
            this.f49775A0 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
            this.f49826k0 = resources.getString(R.string.exo_controls_repeat_off_description);
            this.f49827l0 = resources.getString(R.string.exo_controls_repeat_one_description);
            this.f49829m0 = resources.getString(R.string.exo_controls_repeat_all_description);
            this.f49839r0 = resources.getString(R.string.exo_controls_shuffle_on_description);
            this.f49841s0 = resources.getString(R.string.exo_controls_shuffle_off_description);
            int i10 = 1;
            c11765x.m19008h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
            c11765x.m19008h(this.f49788H, true);
            c11765x.m19008h(this.f49790I, true);
            c11765x.m19008h(imageView5, true);
            c11765x.m19008h(imageView6, true);
            c11765x.m19008h(imageView10, false);
            c11765x.m19008h(imageView, false);
            c11765x.m19008h(imageView11, false);
            c11765x.m19008h(imageView9, this.f49799M0 != 0);
            addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC8045a4(i10, this));
        }
        this.f49834p = ExoPlayer.class;
        this.f49836q = method;
        this.f49838r = method2;
        Class<AbstractSurfaceHolderCallbackC11514m> cls22 = AbstractSurfaceHolderCallbackC11514m.class;
        int i92 = AbstractSurfaceHolderCallbackC11514m.f48977o;
        Method method32 = cls22.getMethod("setScrubbingModeEnabled", cls);
        Method method42 = cls22.getMethod("isScrubbingModeEnabled", null);
        this.f49840s = cls22;
        this.f49842t = method32;
        this.f49844u = method42;
        this.f49813U = (TextView) findViewById(R.id.exo_duration);
        this.f49814V = (TextView) findViewById(R.id.exo_position);
        imageView = (ImageView) findViewById(R.id.exo_subtitle);
        this.f49802O = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this.f49832o);
        }
        imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.f49804P = imageView2;
        ViewOnClickListenerC3667H viewOnClickListenerC3667H3 = new ViewOnClickListenerC3667H(i8, this);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            imageView2.setOnClickListener(viewOnClickListenerC3667H3);
        }
        imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.f49806Q = imageView3;
        ViewOnClickListenerC3667H viewOnClickListenerC3667H22 = new ViewOnClickListenerC3667H(i8, this);
        if (imageView3 != null) {
            imageView3.setVisibility(8);
            imageView3.setOnClickListener(viewOnClickListenerC3667H22);
        }
        findViewById = findViewById(R.id.exo_settings);
        this.f49808R = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this.f49832o);
        }
        findViewById2 = findViewById(R.id.exo_playback_speed);
        this.f49810S = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this.f49832o);
        }
        findViewById3 = findViewById(R.id.exo_audio_track);
        this.f49812T = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(this.f49832o);
        }
        interfaceC11736K = (InterfaceC11736K) findViewById(R.id.exo_progress);
        View findViewById42 = findViewById(R.id.exo_progress_placeholder);
        if (interfaceC11736K != null) {
            this.f49815W = interfaceC11736K;
        } else if (findViewById42 != null) {
            C11746e c11746e = new C11746e(context);
            c11746e.setId(R.id.exo_progress);
            c11746e.setLayoutParams(findViewById42.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById42.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById42);
            viewGroup.removeView(findViewById42);
            viewGroup.addView(c11746e, indexOfChild);
            this.f49815W = c11746e;
        } else {
            this.f49815W = null;
        }
        interfaceC11736K2 = this.f49815W;
        if (interfaceC11736K2 != null) {
            ViewOnClickListenerC11749h viewOnClickListenerC11749h = this.f49832o;
            viewOnClickListenerC11749h.getClass();
            ((C11746e) interfaceC11736K2).f49712J.add(viewOnClickListenerC11749h);
        }
        Resources resources2 = context.getResources();
        this.f49830n = resources2;
        imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
        this.f49786G = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this.f49832o);
        }
        imageView5 = (ImageView) findViewById(R.id.exo_prev);
        this.f49782E = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(resources2.getDrawable(R.drawable.exo_styled_controls_previous, context.getTheme()));
            imageView5.setOnClickListener(this.f49832o);
        }
        imageView6 = (ImageView) findViewById(R.id.exo_next);
        this.f49784F = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(resources2.getDrawable(R.drawable.exo_styled_controls_next, context.getTheme()));
            imageView6.setOnClickListener(this.f49832o);
        }
        Typeface m15861b2 = AbstractC9563k.m15861b(context, R.font.roboto_medium_numbers);
        imageView7 = (ImageView) findViewById(R.id.exo_rew);
        TextView textView3 = (TextView) findViewById(R.id.exo_rew_with_amount);
        if (imageView7 != null) {
            imageView7.setImageDrawable(resources2.getDrawable(R.drawable.exo_styled_controls_simple_rewind, context.getTheme()));
            this.f49790I = imageView7;
            this.f49794K = null;
        } else if (textView3 != null) {
            textView3.setTypeface(m15861b2);
            this.f49794K = textView3;
            this.f49790I = textView3;
        } else {
            this.f49794K = null;
            this.f49790I = null;
        }
        view = this.f49790I;
        if (view != null) {
            view.setOnClickListener(this.f49832o);
        }
        imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
        TextView textView22 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
        if (imageView8 != null) {
            imageView8.setImageDrawable(resources2.getDrawable(R.drawable.exo_styled_controls_simple_fastforward, context.getTheme()));
            this.f49788H = imageView8;
            this.f49792J = null;
        } else if (textView22 != null) {
            textView22.setTypeface(m15861b2);
            this.f49792J = textView22;
            this.f49788H = textView22;
        } else {
            this.f49792J = null;
            this.f49788H = null;
        }
        view2 = this.f49788H;
        if (view2 != null) {
            view2.setOnClickListener(this.f49832o);
        }
        imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.f49796L = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(this.f49832o);
        }
        imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
        this.f49798M = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(this.f49832o);
        }
        this.f49835p0 = resources2.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f49837q0 = resources2.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        imageView11 = (ImageView) findViewById(R.id.exo_vr);
        this.f49800N = imageView11;
        if (imageView11 != null) {
            imageView11.setImageDrawable(resources2.getDrawable(R.drawable.exo_styled_controls_vr, context.getTheme()));
            m18989n(imageView11, false);
        }
        C11765x c11765x2 = new C11765x(this);
        this.f49828m = c11765x2;
        c11765x2.f49867C = true;
        C11755n c11755n2 = new C11755n(this, new String[]{resources2.getString(R.string.exo_controls_playback_speed), resources2.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources2.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources2.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
        this.f49850x = c11755n2;
        this.f49780D = resources2.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.f49848w = recyclerView2;
        recyclerView2.setAdapter(c11755n2);
        getContext();
        recyclerView2.setLayoutManager(new LinearLayoutManager());
        PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
        this.f49778C = popupWindow2;
        if (Build.VERSION.SDK_INT < 23) {
            popupWindow2.setBackgroundDrawable(new ColorDrawable(0));
        }
        popupWindow2.setOnDismissListener(this.f49832o);
        this.f49811S0 = true;
        this.f49776B = new C11747f(getResources());
        this.f49843t0 = resources2.getDrawable(R.drawable.exo_styled_controls_subtitle_on, context.getTheme());
        this.f49845u0 = resources2.getDrawable(R.drawable.exo_styled_controls_subtitle_off, context.getTheme());
        this.f49847v0 = resources2.getString(R.string.exo_controls_cc_enabled_description);
        this.f49849w0 = resources2.getString(R.string.exo_controls_cc_disabled_description);
        this.f49854z = new C11748g(this, 1);
        this.f49774A = new C11748g(this, 0);
        this.f49852y = new C11752k(this, resources2.getStringArray(R.array.exo_controls_playback_speeds), f49773T0);
        this.f49821f0 = resources2.getDrawable(R.drawable.exo_styled_controls_play, context.getTheme());
        this.f49822g0 = resources2.getDrawable(R.drawable.exo_styled_controls_pause, context.getTheme());
        this.f49851x0 = resources2.getDrawable(R.drawable.exo_styled_controls_fullscreen_exit, context.getTheme());
        this.f49853y0 = resources2.getDrawable(R.drawable.exo_styled_controls_fullscreen_enter, context.getTheme());
        this.f49823h0 = resources2.getDrawable(R.drawable.exo_styled_controls_repeat_off, context.getTheme());
        this.f49824i0 = resources2.getDrawable(R.drawable.exo_styled_controls_repeat_one, context.getTheme());
        this.f49825j0 = resources2.getDrawable(R.drawable.exo_styled_controls_repeat_all, context.getTheme());
        this.f49831n0 = resources2.getDrawable(R.drawable.exo_styled_controls_shuffle_on, context.getTheme());
        this.f49833o0 = resources2.getDrawable(R.drawable.exo_styled_controls_shuffle_off, context.getTheme());
        this.f49855z0 = resources2.getString(R.string.exo_controls_fullscreen_exit_description);
        this.f49775A0 = resources2.getString(R.string.exo_controls_fullscreen_enter_description);
        this.f49826k0 = resources2.getString(R.string.exo_controls_repeat_off_description);
        this.f49827l0 = resources2.getString(R.string.exo_controls_repeat_one_description);
        this.f49829m0 = resources2.getString(R.string.exo_controls_repeat_all_description);
        this.f49839r0 = resources2.getString(R.string.exo_controls_shuffle_on_description);
        this.f49841s0 = resources2.getString(R.string.exo_controls_shuffle_off_description);
        int i102 = 1;
        c11765x2.m19008h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        c11765x2.m19008h(this.f49788H, true);
        c11765x2.m19008h(this.f49790I, true);
        c11765x2.m19008h(imageView5, true);
        c11765x2.m19008h(imageView6, true);
        c11765x2.m19008h(imageView10, false);
        c11765x2.m19008h(imageView, false);
        c11765x2.m19008h(imageView11, false);
        c11765x2.m19008h(imageView9, this.f49799M0 != 0);
        addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC8045a4(i102, this));
    }

    /* renamed from: a */
    public static void m18976a(C11760s c11760s, InterfaceC4684e0 interfaceC4684e0, long j8) {
        if (c11760s.f49789H0) {
            if (interfaceC4684e0.mo5680Q0(17) && interfaceC4684e0.mo5680Q0(10)) {
                AbstractC4706p0 mo5733r0 = interfaceC4684e0.mo5733r0();
                int mo42o = mo5733r0.mo42o();
                int i8 = 0;
                while (true) {
                    long m9307m0 = AbstractC5617G.m9307m0(mo5733r0.mo40m(i8, c11760s.f49819d0, 0L).f18438m);
                    if (j8 < m9307m0) {
                        break;
                    }
                    if (i8 == mo42o - 1) {
                        j8 = m9307m0;
                        break;
                    } else {
                        j8 -= m9307m0;
                        i8++;
                    }
                }
                interfaceC4684e0.mo5748z(i8, j8);
            }
        } else if (interfaceC4684e0.mo5680Q0(5)) {
            interfaceC4684e0.mo5720l(j8);
        }
        c11760s.m18994s();
    }

    /* renamed from: c */
    public static boolean m18978c(InterfaceC4684e0 interfaceC4684e0, C4704o0 c4704o0) {
        AbstractC4706p0 mo5733r0;
        int mo42o;
        if (interfaceC4684e0.mo5680Q0(17) && (mo42o = (mo5733r0 = interfaceC4684e0.mo5733r0()).mo42o()) > 1 && mo42o <= 100) {
            for (int i8 = 0; i8 < mo42o; i8++) {
                if (mo5733r0.mo40m(i8, c4704o0, 0L).f18438m != -9223372036854775807L) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f8) {
        InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
        if (interfaceC4684e0 == null || !interfaceC4684e0.mo5680Q0(13)) {
            return;
        }
        InterfaceC4684e0 interfaceC4684e02 = this.f49777B0;
        interfaceC4684e02.mo5710g(new C4673Y(f8, interfaceC4684e02.mo5718k().f18259b));
    }

    /* renamed from: d */
    public final boolean m18979d(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
        if (interfaceC4684e0 == null) {
            return false;
        }
        if (keyCode != 90 && keyCode != 89 && keyCode != 85 && keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 87 && keyCode != 88) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                if (interfaceC4684e0.mo5700b() != 4 && interfaceC4684e0.mo5680Q0(12)) {
                    interfaceC4684e0.mo5654D0();
                }
            } else if (keyCode == 89 && interfaceC4684e0.mo5680Q0(11)) {
                interfaceC4684e0.mo5660G0();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 79 || keyCode == 85) {
                    if (AbstractC5617G.m9297h0(interfaceC4684e0, this.f49787G0)) {
                        AbstractC5617G.m9267L(interfaceC4684e0);
                    } else if (interfaceC4684e0.mo5680Q0(1)) {
                        interfaceC4684e0.mo5716j();
                    }
                } else if (keyCode != 87) {
                    if (keyCode != 88) {
                        if (keyCode == 126) {
                            AbstractC5617G.m9267L(interfaceC4684e0);
                        } else if (keyCode == 127) {
                            String str = AbstractC5617G.f22445a;
                            if (interfaceC4684e0.mo5680Q0(1)) {
                                interfaceC4684e0.mo5716j();
                            }
                        }
                    } else if (interfaceC4684e0.mo5680Q0(7)) {
                        interfaceC4684e0.mo5668K0();
                    }
                } else if (interfaceC4684e0.mo5680Q0(9)) {
                    interfaceC4684e0.mo5652C0();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m18979d(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: e */
    public final void m18980e(AbstractC0797z abstractC0797z, View view) {
        this.f49848w.setAdapter(abstractC0797z);
        m18996u();
        this.f49811S0 = false;
        PopupWindow popupWindow = this.f49778C;
        popupWindow.dismiss();
        this.f49811S0 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i8 = this.f49780D;
        popupWindow.showAsDropDown(view, width - i8, (-popupWindow.getHeight()) - i8);
    }

    /* renamed from: f */
    public final C8354n0 m18981f(C4722x0 c4722x0, int i8) {
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        AbstractC8318Q abstractC8318Q = c4722x0.f18708a;
        int i9 = 0;
        for (int i10 = 0; i10 < abstractC8318Q.size(); i10++) {
            C4720w0 c4720w0 = (C4720w0) abstractC8318Q.get(i10);
            if (c4720w0.f18698b.f18451c == i8) {
                for (int i11 = 0; i11 < c4720w0.f18697a; i11++) {
                    if (c4720w0.m7821d(i11, false)) {
                        C4711s m7818a = c4720w0.m7818a(i11);
                        if ((m7818a.f18555e & 2) == 0) {
                            C11757p c11757p = new C11757p(c4722x0, i10, i11, this.f49776B.m18968c(m7818a));
                            int i12 = i9 + 1;
                            int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                            if (m13903g > objArr.length) {
                                objArr = Arrays.copyOf(objArr, m13903g);
                            }
                            objArr[i9] = c11757p;
                            i9 = i12;
                        }
                    }
                }
            }
        }
        return AbstractC8318Q.m13920n(i9, objArr);
    }

    /* renamed from: g */
    public final void m18982g() {
        C11765x c11765x = this.f49828m;
        int i8 = c11765x.f49893z;
        if (i8 == 3 || i8 == 2) {
            return;
        }
        c11765x.m19006f();
        if (!c11765x.f49867C) {
            c11765x.m19009i(2);
        } else if (c11765x.f49893z == 1) {
            c11765x.f49880m.start();
        } else {
            c11765x.f49881n.start();
        }
    }

    public InterfaceC4684e0 getPlayer() {
        return this.f49777B0;
    }

    public int getRepeatToggleModes() {
        return this.f49799M0;
    }

    public boolean getShowShuffleButton() {
        return this.f49828m.m19004b(this.f49798M);
    }

    public boolean getShowSubtitleButton() {
        return this.f49828m.m19004b(this.f49802O);
    }

    public int getShowTimeoutMs() {
        return this.f49793J0;
    }

    public boolean getShowVrButton() {
        return this.f49828m.m19004b(this.f49800N);
    }

    /* renamed from: h */
    public final boolean m18983h(InterfaceC4684e0 interfaceC4684e0) {
        Class cls;
        return (interfaceC4684e0 == null || (cls = this.f49840s) == null || !cls.isAssignableFrom(interfaceC4684e0.getClass())) ? false : true;
    }

    /* renamed from: i */
    public final boolean m18984i(InterfaceC4684e0 interfaceC4684e0) {
        Class cls;
        return (interfaceC4684e0 == null || (cls = this.f49834p) == null || !cls.isAssignableFrom(interfaceC4684e0.getClass())) ? false : true;
    }

    /* renamed from: j */
    public final boolean m18985j() {
        C11765x c11765x = this.f49828m;
        return c11765x.f49893z == 0 && c11765x.f49868a.m18987l();
    }

    /* renamed from: k */
    public final boolean m18986k(InterfaceC4684e0 interfaceC4684e0) {
        try {
            if (m18984i(interfaceC4684e0)) {
                Method method = this.f49838r;
                method.getClass();
                Object invoke = method.invoke(interfaceC4684e0, null);
                invoke.getClass();
                if (((Boolean) invoke).booleanValue()) {
                    return true;
                }
            }
            if (!m18983h(interfaceC4684e0)) {
                return false;
            }
            Method method2 = this.f49844u;
            method2.getClass();
            Object invoke2 = method2.invoke(interfaceC4684e0, null);
            invoke2.getClass();
            return ((Boolean) invoke2).booleanValue();
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e8) {
            e = e8;
            throw new RuntimeException(e);
        }
    }

    /* renamed from: l */
    public final boolean m18987l() {
        return getVisibility() == 0;
    }

    /* renamed from: m */
    public final void m18988m() {
        m18992q();
        m18991p();
        m18995t();
        m18997v();
        m18999x();
        m18993r();
        m18998w();
    }

    /* renamed from: n */
    public final void m18989n(View view, boolean z8) {
        if (view == null) {
            return;
        }
        view.setEnabled(z8);
        view.setAlpha(z8 ? this.f49835p0 : this.f49837q0);
    }

    /* renamed from: o */
    public final void m18990o(boolean z8) {
        InterfaceC11727B interfaceC11727B;
        if (this.f49781D0 == z8) {
            return;
        }
        this.f49781D0 = z8;
        String str = this.f49775A0;
        Drawable drawable = this.f49853y0;
        String str2 = this.f49855z0;
        Drawable drawable2 = this.f49851x0;
        ImageView imageView = this.f49804P;
        if (imageView != null) {
            if (z8) {
                imageView.setImageDrawable(drawable2);
                imageView.setContentDescription(str2);
            } else {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            }
        }
        ImageView imageView2 = this.f49806Q;
        if (imageView2 != null) {
            if (z8) {
                imageView2.setImageDrawable(drawable2);
                imageView2.setContentDescription(str2);
            } else {
                imageView2.setImageDrawable(drawable);
                imageView2.setContentDescription(str);
            }
        }
        InterfaceC11750i interfaceC11750i = this.f49779C0;
        if (interfaceC11750i == null || (interfaceC11727B = ((ViewOnClickListenerC11767z) interfaceC11750i).f49897o.f49606I) == null) {
            return;
        }
        ((InterfaceC5040a) ((C0070g0) interfaceC11727B).f232n).mo15a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C11765x c11765x = this.f49828m;
        c11765x.f49868a.addOnLayoutChangeListener(c11765x.f49891x);
        this.f49783E0 = true;
        if (m18985j()) {
            c11765x.m19007g();
        }
        m18988m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C11765x c11765x = this.f49828m;
        c11765x.f49868a.removeOnLayoutChangeListener(c11765x.f49891x);
        this.f49783E0 = false;
        removeCallbacks(this.f49820e0);
        c11765x.m19006f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        View view = this.f49828m.f49869b;
        if (view != null) {
            view.layout(0, 0, i10 - i8, i11 - i9);
        }
    }

    /* renamed from: p */
    public final void m18991p() {
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        if (m18987l() && this.f49783E0) {
            InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
            if (interfaceC4684e0 != null) {
                z9 = (this.f49785F0 && m18978c(interfaceC4684e0, this.f49819d0)) ? interfaceC4684e0.mo5680Q0(10) : interfaceC4684e0.mo5680Q0(5);
                z10 = interfaceC4684e0.mo5680Q0(7);
                z11 = interfaceC4684e0.mo5680Q0(11);
                z12 = interfaceC4684e0.mo5680Q0(12);
                z8 = interfaceC4684e0.mo5680Q0(9);
            } else {
                z8 = false;
                z9 = false;
                z10 = false;
                z11 = false;
                z12 = false;
            }
            Resources resources = this.f49830n;
            View view = this.f49790I;
            if (z11) {
                InterfaceC4684e0 interfaceC4684e02 = this.f49777B0;
                int mo5672M0 = (int) ((interfaceC4684e02 != null ? interfaceC4684e02.mo5672M0() : 5000L) / 1000);
                TextView textView = this.f49794K;
                if (textView != null) {
                    textView.setText(String.valueOf(mo5672M0));
                }
                if (view != null) {
                    view.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, mo5672M0, Integer.valueOf(mo5672M0)));
                }
            }
            View view2 = this.f49788H;
            if (z12) {
                InterfaceC4684e0 interfaceC4684e03 = this.f49777B0;
                int mo5736t = (int) ((interfaceC4684e03 != null ? interfaceC4684e03.mo5736t() : 15000L) / 1000);
                TextView textView2 = this.f49792J;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(mo5736t));
                }
                if (view2 != null) {
                    view2.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, mo5736t, Integer.valueOf(mo5736t)));
                }
            }
            m18989n(this.f49782E, z10);
            m18989n(view, z11);
            m18989n(view2, z12);
            m18989n(this.f49784F, z8);
            InterfaceC11736K interfaceC11736K = this.f49815W;
            if (interfaceC11736K != null) {
                ((C11746e) interfaceC11736K).setEnabled(z9);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r1.mo5733r0().m7797p() == false) goto L26;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18992q() {
        ImageView imageView;
        boolean z8;
        if (m18987l() && this.f49783E0 && (imageView = this.f49786G) != null) {
            boolean m9297h0 = AbstractC5617G.m9297h0(this.f49777B0, this.f49787G0);
            Drawable drawable = m9297h0 ? this.f49821f0 : this.f49822g0;
            int i8 = m9297h0 ? R.string.exo_controls_play_description : R.string.exo_controls_pause_description;
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(this.f49830n.getString(i8));
            InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
            if (interfaceC4684e0 != null) {
                z8 = true;
                if (interfaceC4684e0.mo5680Q0(1)) {
                    if (interfaceC4684e0.mo5680Q0(17)) {
                    }
                    m18989n(imageView, z8);
                }
            }
            z8 = false;
            m18989n(imageView, z8);
        }
    }

    /* renamed from: r */
    public final void m18993r() {
        C11752k c11752k;
        InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
        if (interfaceC4684e0 == null) {
            return;
        }
        float f8 = interfaceC4684e0.mo5718k().f18258a;
        float f9 = Float.MAX_VALUE;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            c11752k = this.f49852y;
            float[] fArr = c11752k.f49753d;
            if (i8 >= fArr.length) {
                break;
            }
            float abs = Math.abs(f8 - fArr[i8]);
            if (abs < f9) {
                i9 = i8;
                f9 = abs;
            }
            i8++;
        }
        c11752k.f49754e = i9;
        String str = c11752k.f49752c[i9];
        C11755n c11755n = this.f49850x;
        c11755n.f49761d[0] = str;
        m18989n(this.f49808R, c11755n.m18975f(1) || c11755n.m18975f(0));
    }

    /* renamed from: s */
    public final void m18994s() {
        long j8;
        long j9;
        if (m18987l() && this.f49783E0) {
            InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
            if (interfaceC4684e0 == null || !interfaceC4684e0.mo5680Q0(16)) {
                j8 = 0;
                j9 = 0;
            } else {
                j8 = interfaceC4684e0.mo5744x() + this.f49809R0;
                j9 = interfaceC4684e0.mo5749z0() + this.f49809R0;
            }
            TextView textView = this.f49814V;
            if (textView != null && !this.f49791I0) {
                textView.setText(AbstractC5617G.m9264I(this.f49816a0, this.f49817b0, j8));
            }
            InterfaceC11736K interfaceC11736K = this.f49815W;
            if (interfaceC11736K != null) {
                C11746e c11746e = (C11746e) interfaceC11736K;
                c11746e.setPosition(j8);
                if (m18986k(interfaceC4684e0)) {
                    j9 = j8;
                }
                c11746e.setBufferedPosition(j9);
            }
            RunnableC10124e runnableC10124e = this.f49820e0;
            removeCallbacks(runnableC10124e);
            int mo5700b = interfaceC4684e0 == null ? 1 : interfaceC4684e0.mo5700b();
            if (interfaceC4684e0 != null && interfaceC4684e0.mo5673N()) {
                long min = Math.min(interfaceC11736K != null ? ((C11746e) interfaceC11736K).getPreferredUpdateDelay() : 1000L, 1000 - (j8 % 1000));
                float f8 = interfaceC4684e0.mo5718k().f18258a;
                postDelayed(runnableC10124e, AbstractC5617G.m9300j(f8 > 0.0f ? (long) (min / f8) : 1000L, this.f49797L0, 1000L));
            } else {
                if (mo5700b == 4 || mo5700b == 1) {
                    return;
                }
                postDelayed(runnableC10124e, 1000L);
            }
        }
    }

    public void setAnimationEnabled(boolean z8) {
        this.f49828m.f49867C = z8;
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(InterfaceC11750i interfaceC11750i) {
        this.f49779C0 = interfaceC11750i;
        boolean z8 = interfaceC11750i != null;
        ImageView imageView = this.f49804P;
        if (imageView != null) {
            if (z8) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z9 = interfaceC11750i != null;
        ImageView imageView2 = this.f49806Q;
        if (imageView2 == null) {
            return;
        }
        if (z9) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void setPlayer(InterfaceC4684e0 interfaceC4684e0) {
        AbstractC3489c.m6426F(Looper.myLooper() == Looper.getMainLooper());
        AbstractC3489c.m6489z(interfaceC4684e0 == null || interfaceC4684e0.mo5684S0() == Looper.getMainLooper());
        InterfaceC4684e0 interfaceC4684e02 = this.f49777B0;
        if (interfaceC4684e02 == interfaceC4684e0) {
            return;
        }
        ViewOnClickListenerC11749h viewOnClickListenerC11749h = this.f49832o;
        if (interfaceC4684e02 != null) {
            interfaceC4684e02.mo5738u(viewOnClickListenerC11749h);
        }
        this.f49777B0 = interfaceC4684e0;
        if (interfaceC4684e0 != null) {
            interfaceC4684e0.mo5656E0(viewOnClickListenerC11749h);
        }
        m18988m();
    }

    public void setRepeatToggleModes(int i8) {
        this.f49799M0 = i8;
        InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
        if (interfaceC4684e0 != null && interfaceC4684e0.mo5680Q0(15)) {
            int mo5704d = this.f49777B0.mo5704d();
            if (i8 == 0 && mo5704d != 0) {
                this.f49777B0.mo5714i(0);
            } else if (i8 == 1 && mo5704d == 2) {
                this.f49777B0.mo5714i(1);
            } else if (i8 == 2 && mo5704d == 1) {
                this.f49777B0.mo5714i(2);
            }
        }
        this.f49828m.m19008h(this.f49796L, i8 != 0);
        m18995t();
    }

    public void setShowFastForwardButton(boolean z8) {
        this.f49828m.m19008h(this.f49788H, z8);
        m18991p();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z8) {
        this.f49785F0 = z8;
        m18998w();
    }

    public void setShowNextButton(boolean z8) {
        this.f49828m.m19008h(this.f49784F, z8);
        m18991p();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z8) {
        this.f49787G0 = z8;
        m18992q();
    }

    public void setShowPreviousButton(boolean z8) {
        this.f49828m.m19008h(this.f49782E, z8);
        m18991p();
    }

    public void setShowRewindButton(boolean z8) {
        this.f49828m.m19008h(this.f49790I, z8);
        m18991p();
    }

    public void setShowShuffleButton(boolean z8) {
        this.f49828m.m19008h(this.f49798M, z8);
        m18997v();
    }

    public void setShowSubtitleButton(boolean z8) {
        this.f49828m.m19008h(this.f49802O, z8);
    }

    public void setShowTimeoutMs(int i8) {
        this.f49793J0 = i8;
        if (m18985j()) {
            this.f49828m.m19007g();
        }
    }

    public void setShowVrButton(boolean z8) {
        this.f49828m.m19008h(this.f49800N, z8);
    }

    public void setTimeBarMinUpdateInterval(int i8) {
        this.f49797L0 = AbstractC5617G.m9298i(i8, 16, 1000);
    }

    public void setTimeBarScrubbingEnabled(boolean z8) {
        this.f49795K0 = z8;
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f49800N;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            m18989n(imageView, onClickListener != null);
        }
    }

    /* renamed from: t */
    public final void m18995t() {
        ImageView imageView;
        if (m18987l() && this.f49783E0 && (imageView = this.f49796L) != null) {
            if (this.f49799M0 == 0) {
                m18989n(imageView, false);
                return;
            }
            InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
            String str = this.f49826k0;
            Drawable drawable = this.f49823h0;
            if (interfaceC4684e0 == null || !interfaceC4684e0.mo5680Q0(15)) {
                m18989n(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            m18989n(imageView, true);
            int mo5704d = interfaceC4684e0.mo5704d();
            if (mo5704d == 0) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else if (mo5704d == 1) {
                imageView.setImageDrawable(this.f49824i0);
                imageView.setContentDescription(this.f49827l0);
            } else {
                if (mo5704d != 2) {
                    return;
                }
                imageView.setImageDrawable(this.f49825j0);
                imageView.setContentDescription(this.f49829m0);
            }
        }
    }

    /* renamed from: u */
    public final void m18996u() {
        RecyclerView recyclerView = this.f49848w;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i8 = this.f49780D;
        int min = Math.min(recyclerView.getMeasuredWidth(), width - (i8 * 2));
        PopupWindow popupWindow = this.f49778C;
        popupWindow.setWidth(min);
        popupWindow.setHeight(Math.min(getHeight() - (i8 * 2), recyclerView.getMeasuredHeight()));
    }

    /* renamed from: v */
    public final void m18997v() {
        ImageView imageView;
        if (m18987l() && this.f49783E0 && (imageView = this.f49798M) != null) {
            InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
            if (!this.f49828m.m19004b(imageView)) {
                m18989n(imageView, false);
                return;
            }
            String str = this.f49841s0;
            Drawable drawable = this.f49833o0;
            if (interfaceC4684e0 == null || !interfaceC4684e0.mo5680Q0(14)) {
                m18989n(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            m18989n(imageView, true);
            if (interfaceC4684e0.mo5745x0()) {
                drawable = this.f49831n0;
            }
            imageView.setImageDrawable(drawable);
            if (interfaceC4684e0.mo5745x0()) {
                str = this.f49839r0;
            }
            imageView.setContentDescription(str);
        }
    }

    /* renamed from: w */
    public final void m18998w() {
        boolean z8;
        long j8;
        int i8;
        int i9;
        AbstractC4706p0 abstractC4706p0;
        boolean z9;
        InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
        if (interfaceC4684e0 == null) {
            return;
        }
        boolean z10 = this.f49785F0;
        boolean z11 = false;
        boolean z12 = true;
        C4704o0 c4704o0 = this.f49819d0;
        this.f49789H0 = z10 && m18978c(interfaceC4684e0, c4704o0);
        long j9 = 0;
        this.f49809R0 = 0L;
        AbstractC4706p0 mo5733r0 = interfaceC4684e0.mo5680Q0(17) ? interfaceC4684e0.mo5733r0() : AbstractC4706p0.f18442a;
        long j10 = -9223372036854775807L;
        if (mo5733r0.m7797p()) {
            z8 = true;
            if (interfaceC4684e0.mo5680Q0(16)) {
                long mo5677P = interfaceC4684e0.mo5677P();
                if (mo5677P != -9223372036854775807L) {
                    j8 = AbstractC5617G.m9277V(mo5677P);
                    i8 = 0;
                }
            }
            j8 = 0;
            i8 = 0;
        } else {
            int mo5699a0 = interfaceC4684e0.mo5699a0();
            boolean z13 = this.f49789H0;
            int i10 = z13 ? 0 : mo5699a0;
            int mo42o = z13 ? mo5733r0.mo42o() - 1 : mo5699a0;
            long j11 = 0;
            i8 = 0;
            while (true) {
                if (i10 > mo42o) {
                    break;
                }
                long j12 = j9;
                if (i10 == mo5699a0) {
                    this.f49809R0 = AbstractC5617G.m9307m0(j11);
                }
                mo5733r0.m7796n(i10, c4704o0);
                if (c4704o0.f18438m == j10) {
                    AbstractC3489c.m6426F(this.f49789H0 ^ z12);
                    break;
                }
                int i11 = c4704o0.f18439n;
                while (i11 <= c4704o0.f18440o) {
                    C4700m0 c4700m0 = this.f49818c0;
                    mo5733r0.mo38f(i11, c4700m0, z11);
                    long j13 = j10;
                    C4677b c4677b = c4700m0.f18401g;
                    int i12 = c4677b.f18297d;
                    long j14 = j12;
                    while (i12 < c4677b.f18294a) {
                        long m7782d = c4700m0.m7782d(i12);
                        if (m7782d == Long.MIN_VALUE) {
                            long j15 = c4700m0.f18398d;
                            if (j15 != j13) {
                                m7782d = j15;
                            }
                            i9 = mo5699a0;
                            abstractC4706p0 = mo5733r0;
                            i12++;
                            mo5699a0 = i9;
                            mo5733r0 = abstractC4706p0;
                        }
                        long j16 = m7782d + c4700m0.f18399e;
                        if (j16 >= j14) {
                            long[] jArr = this.f49801N0;
                            if (i8 == jArr.length) {
                                int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                this.f49801N0 = Arrays.copyOf(jArr, length);
                                this.f49803O0 = Arrays.copyOf(this.f49803O0, length);
                            }
                            this.f49801N0[i8] = AbstractC5617G.m9307m0(j16 + j11);
                            boolean[] zArr = this.f49803O0;
                            C4675a m7757a = c4700m0.f18401g.m7757a(i12);
                            int i13 = m7757a.f18275b;
                            i9 = mo5699a0;
                            if (i13 == -1) {
                                abstractC4706p0 = mo5733r0;
                            } else {
                                int i14 = 0;
                                while (i14 < i13) {
                                    int i15 = i14;
                                    int i16 = m7757a.f18279f[i15];
                                    abstractC4706p0 = mo5733r0;
                                    if (i16 != 0 && i16 != 1) {
                                        i14 = i15 + 1;
                                        mo5733r0 = abstractC4706p0;
                                    }
                                }
                                abstractC4706p0 = mo5733r0;
                                z9 = false;
                                zArr[i8] = !z9;
                                i8++;
                                i12++;
                                mo5699a0 = i9;
                                mo5733r0 = abstractC4706p0;
                            }
                            z9 = true;
                            zArr[i8] = !z9;
                            i8++;
                            i12++;
                            mo5699a0 = i9;
                            mo5733r0 = abstractC4706p0;
                        }
                        i9 = mo5699a0;
                        abstractC4706p0 = mo5733r0;
                        i12++;
                        mo5699a0 = i9;
                        mo5733r0 = abstractC4706p0;
                    }
                    i11++;
                    j10 = j13;
                    j12 = j14;
                    mo5733r0 = mo5733r0;
                    z11 = false;
                }
                j11 += c4704o0.f18438m;
                i10++;
                j9 = j12;
                mo5733r0 = mo5733r0;
                z11 = false;
                z12 = true;
            }
            z8 = true;
            j8 = j11;
        }
        long m9307m0 = AbstractC5617G.m9307m0(j8);
        TextView textView = this.f49813U;
        if (textView != null) {
            textView.setText(AbstractC5617G.m9264I(this.f49816a0, this.f49817b0, m9307m0));
        }
        InterfaceC11736K interfaceC11736K = this.f49815W;
        if (interfaceC11736K != null) {
            C11746e c11746e = (C11746e) interfaceC11736K;
            c11746e.setDuration(m9307m0);
            long[] jArr2 = this.f49805P0;
            int length2 = jArr2.length;
            int i17 = i8 + length2;
            long[] jArr3 = this.f49801N0;
            if (i17 > jArr3.length) {
                this.f49801N0 = Arrays.copyOf(jArr3, i17);
                this.f49803O0 = Arrays.copyOf(this.f49803O0, i17);
            }
            System.arraycopy(jArr2, 0, this.f49801N0, i8, length2);
            System.arraycopy(this.f49807Q0, 0, this.f49803O0, i8, length2);
            long[] jArr4 = this.f49801N0;
            boolean[] zArr2 = this.f49803O0;
            if (i17 != 0 && (jArr4 == null || zArr2 == null)) {
                z8 = false;
            }
            AbstractC3489c.m6489z(z8);
            c11746e.f49727b0 = i17;
            c11746e.f49728c0 = jArr4;
            c11746e.f49729d0 = zArr2;
            c11746e.m18964e();
        }
        m18994s();
    }

    /* renamed from: x */
    public final void m18999x() {
        C11748g c11748g = this.f49854z;
        c11748g.getClass();
        List list = Collections.EMPTY_LIST;
        c11748g.f49745c = list;
        C11748g c11748g2 = this.f49774A;
        c11748g2.getClass();
        c11748g2.f49745c = list;
        InterfaceC4684e0 interfaceC4684e0 = this.f49777B0;
        ImageView imageView = this.f49802O;
        if (interfaceC4684e0 != null && interfaceC4684e0.mo5680Q0(30) && this.f49777B0.mo5680Q0(29)) {
            C4722x0 mo5663I = this.f49777B0.mo5663I();
            C8354n0 m18981f = m18981f(mo5663I, 1);
            c11748g2.f49745c = m18981f;
            C11760s c11760s = c11748g2.f49748f;
            InterfaceC4684e0 interfaceC4684e02 = c11760s.f49777B0;
            interfaceC4684e02.getClass();
            C4718v0 mo5747y0 = interfaceC4684e02.mo5747y0();
            boolean isEmpty = m18981f.isEmpty();
            C11755n c11755n = c11760s.f49850x;
            if (!isEmpty) {
                if (c11748g2.m18971f(mo5747y0)) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= m18981f.f35982p) {
                            break;
                        }
                        C11757p c11757p = (C11757p) m18981f.get(i8);
                        if (c11757p.f49766a.f18701e[c11757p.f49767b]) {
                            c11755n.f49761d[1] = c11757p.f49768c;
                            break;
                        }
                        i8++;
                    }
                } else {
                    c11755n.f49761d[1] = c11760s.getResources().getString(R.string.exo_track_selection_auto);
                }
            } else {
                c11755n.f49761d[1] = c11760s.getResources().getString(R.string.exo_track_selection_none);
            }
            if (this.f49828m.m19004b(imageView)) {
                c11748g.m18972g(m18981f(mo5663I, 3));
            } else {
                c11748g.m18972g(C8354n0.f35980q);
            }
        }
        m18989n(imageView, c11748g.mo1827a() > 0);
        C11755n c11755n2 = this.f49850x;
        m18989n(this.f49808R, c11755n2.m18975f(1) || c11755n2.m18975f(0));
    }

    public void setProgressUpdateListener(InterfaceC11753l interfaceC11753l) {
    }
}
