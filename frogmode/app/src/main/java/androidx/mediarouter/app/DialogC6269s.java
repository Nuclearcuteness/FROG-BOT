package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.C6044h;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import p095L.C2770w;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p303j.DialogInterfaceC8864h;
import p334m1.AbstractC10109a;
import p384s.C10825e;
import p403u3.C11272S;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12104p;

/* renamed from: androidx.mediarouter.app.s */
/* loaded from: classes3.dex */
public final class DialogC6269s extends DialogInterfaceC8864h {

    /* renamed from: B0 */
    public static final int f25174B0;

    /* renamed from: A */
    public Button f25175A;

    /* renamed from: A0 */
    public final RunnableC6258h f25176A0;

    /* renamed from: B */
    public ImageButton f25177B;

    /* renamed from: C */
    public MediaRouteExpandCollapseButton f25178C;

    /* renamed from: D */
    public FrameLayout f25179D;

    /* renamed from: E */
    public LinearLayout f25180E;

    /* renamed from: F */
    public FrameLayout f25181F;

    /* renamed from: G */
    public ImageView f25182G;

    /* renamed from: H */
    public TextView f25183H;

    /* renamed from: I */
    public TextView f25184I;

    /* renamed from: J */
    public TextView f25185J;

    /* renamed from: K */
    public final boolean f25186K;

    /* renamed from: L */
    public final boolean f25187L;

    /* renamed from: M */
    public LinearLayout f25188M;

    /* renamed from: N */
    public RelativeLayout f25189N;

    /* renamed from: O */
    public LinearLayout f25190O;

    /* renamed from: P */
    public View f25191P;

    /* renamed from: Q */
    public OverlayListView f25192Q;

    /* renamed from: R */
    public C6268r f25193R;

    /* renamed from: S */
    public ArrayList f25194S;

    /* renamed from: T */
    public HashSet f25195T;

    /* renamed from: U */
    public HashSet f25196U;

    /* renamed from: V */
    public HashSet f25197V;

    /* renamed from: W */
    public SeekBar f25198W;

    /* renamed from: X */
    public C6267q f25199X;

    /* renamed from: Y */
    public C12066A f25200Y;

    /* renamed from: Z */
    public int f25201Z;

    /* renamed from: a0 */
    public int f25202a0;

    /* renamed from: b0 */
    public int f25203b0;

    /* renamed from: c0 */
    public final int f25204c0;

    /* renamed from: d0 */
    public HashMap f25205d0;

    /* renamed from: e0 */
    public C2770w f25206e0;

    /* renamed from: f0 */
    public final C6266p f25207f0;

    /* renamed from: g0 */
    public PlaybackStateCompat f25208g0;

    /* renamed from: h0 */
    public MediaDescriptionCompat f25209h0;

    /* renamed from: i0 */
    public AsyncTaskC6265o f25210i0;

    /* renamed from: j0 */
    public Bitmap f25211j0;

    /* renamed from: k0 */
    public Uri f25212k0;

    /* renamed from: l0 */
    public boolean f25213l0;

    /* renamed from: m0 */
    public Bitmap f25214m0;

    /* renamed from: n0 */
    public int f25215n0;

    /* renamed from: o0 */
    public boolean f25216o0;

    /* renamed from: p0 */
    public boolean f25217p0;

    /* renamed from: q0 */
    public boolean f25218q0;

    /* renamed from: r0 */
    public boolean f25219r0;

    /* renamed from: s */
    public final C12068C f25220s;

    /* renamed from: s0 */
    public boolean f25221s0;

    /* renamed from: t */
    public final C6239F f25222t;

    /* renamed from: t0 */
    public int f25223t0;

    /* renamed from: u */
    public final C12066A f25224u;

    /* renamed from: u0 */
    public int f25225u0;

    /* renamed from: v */
    public final Context f25226v;

    /* renamed from: v0 */
    public int f25227v0;

    /* renamed from: w */
    public boolean f25228w;

    /* renamed from: w0 */
    public Interpolator f25229w0;

    /* renamed from: x */
    public boolean f25230x;

    /* renamed from: x0 */
    public final Interpolator f25231x0;

    /* renamed from: y */
    public int f25232y;

    /* renamed from: y0 */
    public final Interpolator f25233y0;

    /* renamed from: z */
    public Button f25234z;

    /* renamed from: z0 */
    public final AccessibilityManager f25235z0;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
        f25174B0 = (int) TimeUnit.SECONDS.toMillis(30L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogC6269s(Context context) {
        super(r4, r1 == 0 ? AbstractC4881d.m8071E(r4) : r1);
        ContextThemeWrapper m8108l = AbstractC4881d.m8108l(context, true);
        int m8073G = AbstractC4881d.m8073G(m8108l, R.attr.mediaRouteTheme);
        this.f25186K = true;
        this.f25176A0 = new RunnableC6258h(0, this);
        Context context2 = getContext();
        this.f25226v = context2;
        this.f25207f0 = new C6266p(this, 0);
        this.f25220s = C12068C.m19245d(context2);
        this.f25187L = C12068C.m19249h();
        this.f25222t = new C6239F(this, 3);
        this.f25224u = C12068C.m19248g();
        m10677r(C12068C.m19246e());
        this.f25204c0 = context2.getResources().getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_padding_top);
        this.f25235z0 = (AccessibilityManager) context2.getSystemService("accessibility");
        this.f25231x0 = AnimationUtils.loadInterpolator(m8108l, R.interpolator.mr_linear_out_slow_in);
        this.f25233y0 = AnimationUtils.loadInterpolator(m8108l, R.interpolator.mr_fast_out_slow_in);
        new AccelerateDecelerateInterpolator();
    }

    /* renamed from: q */
    public static void m10669q(View view, int i8) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i8;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: j */
    public final void m10670j(View view, int i8) {
        C6261k c6261k = new C6261k(view.getLayoutParams().height, i8, view, 0);
        c6261k.setDuration(this.f25223t0);
        c6261k.setInterpolator(this.f25229w0);
        view.startAnimation(c6261k);
    }

    /* renamed from: k */
    public final boolean m10671k() {
        return (this.f25209h0 == null && this.f25208g0 == null) ? false : true;
    }

    /* renamed from: l */
    public final void m10672l(boolean z8) {
        HashSet hashSet;
        int firstVisiblePosition = this.f25192Q.getFirstVisiblePosition();
        for (int i8 = 0; i8 < this.f25192Q.getChildCount(); i8++) {
            View childAt = this.f25192Q.getChildAt(i8);
            C12066A c12066a = (C12066A) this.f25193R.getItem(firstVisiblePosition + i8);
            if (!z8 || (hashSet = this.f25195T) == null || !hashSet.contains(c12066a)) {
                ((LinearLayout) childAt.findViewById(R.id.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
        }
        ArrayList arrayList = this.f25192Q.f25093m;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            C6248O c6248o = (C6248O) obj;
            c6248o.f25090j = true;
            c6248o.f25091k = true;
            C11272S c11272s = c6248o.f25092l;
            if (c11272s != null) {
                DialogC6269s dialogC6269s = (DialogC6269s) c11272s.f47927o;
                dialogC6269s.f25197V.remove((C12066A) c11272s.f47926n);
                dialogC6269s.f25193R.notifyDataSetChanged();
            }
        }
        if (z8) {
            return;
        }
        m10673m(false);
    }

    /* renamed from: m */
    public final void m10673m(boolean z8) {
        this.f25195T = null;
        this.f25196U = null;
        this.f25219r0 = false;
        if (this.f25221s0) {
            this.f25221s0 = false;
            m10681v(z8);
        }
        this.f25192Q.setEnabled(true);
    }

    /* renamed from: n */
    public final int m10674n(int i8, int i9) {
        return i8 >= i9 ? (int) (((this.f25232y * i9) / i8) + 0.5f) : (int) (((this.f25232y * 9.0f) / 16.0f) + 0.5f);
    }

    /* renamed from: o */
    public final int m10675o(boolean z8) {
        if (!z8 && this.f25190O.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.f25188M.getPaddingBottom() + this.f25188M.getPaddingTop();
        if (z8) {
            paddingBottom += this.f25189N.getMeasuredHeight();
        }
        if (this.f25190O.getVisibility() == 0) {
            paddingBottom += this.f25190O.getMeasuredHeight();
        }
        return (z8 && this.f25190O.getVisibility() == 0) ? this.f25191P.getMeasuredHeight() + paddingBottom : paddingBottom;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25230x = true;
        this.f25220s.m19252a(C12104p.f51059c, this.f25222t, 2);
        m10677r(C12068C.m19246e());
    }

    @Override // p303j.DialogInterfaceC8864h, p303j.AbstractDialogC8879w, p251d.DialogC6804n, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setContentView(R.layout.mr_controller_material_dialog_b);
        findViewById(android.R.id.button3).setVisibility(8);
        ViewOnClickListenerC6264n viewOnClickListenerC6264n = new ViewOnClickListenerC6264n(this, 0);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mr_expandable_area);
        this.f25179D = frameLayout;
        frameLayout.setOnClickListener(new ViewOnClickListenerC6264n(this, 2));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mr_dialog_area);
        this.f25180E = linearLayout;
        linearLayout.setOnClickListener(new ViewOnClickListenerC6259i());
        Context context = this.f25226v;
        int m8072F = AbstractC4881d.m8072F(context, R.attr.colorPrimary);
        if (AbstractC10109a.m16164c(m8072F, AbstractC4881d.m8072F(context, android.R.attr.colorBackground)) < 3.0d) {
            m8072F = AbstractC4881d.m8072F(context, R.attr.colorAccent);
        }
        Button button = (Button) findViewById(android.R.id.button2);
        this.f25234z = button;
        button.setText(R.string.mr_controller_disconnect);
        this.f25234z.setTextColor(m8072F);
        this.f25234z.setOnClickListener(viewOnClickListenerC6264n);
        Button button2 = (Button) findViewById(android.R.id.button1);
        this.f25175A = button2;
        button2.setText(R.string.mr_controller_stop_casting);
        this.f25175A.setTextColor(m8072F);
        this.f25175A.setOnClickListener(viewOnClickListenerC6264n);
        this.f25185J = (TextView) findViewById(R.id.mr_name);
        ((ImageButton) findViewById(R.id.mr_close)).setOnClickListener(viewOnClickListenerC6264n);
        this.f25181F = (FrameLayout) findViewById(R.id.mr_default_control);
        ViewOnClickListenerC6264n viewOnClickListenerC6264n2 = new ViewOnClickListenerC6264n(this, 3);
        ImageView imageView = (ImageView) findViewById(R.id.mr_art);
        this.f25182G = imageView;
        imageView.setOnClickListener(viewOnClickListenerC6264n2);
        findViewById(R.id.mr_control_title_container).setOnClickListener(viewOnClickListenerC6264n2);
        this.f25188M = (LinearLayout) findViewById(R.id.mr_media_main_control);
        this.f25191P = findViewById(R.id.mr_control_divider);
        this.f25189N = (RelativeLayout) findViewById(R.id.mr_playback_control);
        this.f25183H = (TextView) findViewById(R.id.mr_control_title);
        this.f25184I = (TextView) findViewById(R.id.mr_control_subtitle);
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_control_playback_ctrl);
        this.f25177B = imageButton;
        imageButton.setOnClickListener(viewOnClickListenerC6264n);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.mr_volume_control);
        this.f25190O = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mr_volume_slider);
        this.f25198W = seekBar;
        C12066A c12066a = this.f25224u;
        seekBar.setTag(c12066a);
        C6267q c6267q = new C6267q(this);
        this.f25199X = c6267q;
        this.f25198W.setOnSeekBarChangeListener(c6267q);
        this.f25192Q = (OverlayListView) findViewById(R.id.mr_volume_group_list);
        this.f25194S = new ArrayList();
        C6268r c6268r = new C6268r(this, this.f25192Q.getContext(), this.f25194S);
        this.f25193R = c6268r;
        this.f25192Q.setAdapter((ListAdapter) c6268r);
        this.f25197V = new HashSet();
        LinearLayout linearLayout3 = this.f25188M;
        OverlayListView overlayListView = this.f25192Q;
        boolean m10676p = m10676p();
        int m8072F2 = AbstractC4881d.m8072F(context, R.attr.colorPrimary);
        int m8072F3 = AbstractC4881d.m8072F(context, R.attr.colorPrimaryDark);
        if (m10676p && AbstractC4881d.m8118x(context) == -570425344) {
            m8072F3 = m8072F2;
            m8072F2 = -1;
        }
        linearLayout3.setBackgroundColor(m8072F2);
        overlayListView.setBackgroundColor(m8072F3);
        linearLayout3.setTag(Integer.valueOf(m8072F2));
        overlayListView.setTag(Integer.valueOf(m8072F3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.f25198W;
        LinearLayout linearLayout4 = this.f25188M;
        int m8118x = AbstractC4881d.m8118x(context);
        if (Color.alpha(m8118x) != 255) {
            m8118x = AbstractC10109a.m16167f(m8118x, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.m10634a(m8118x, m8118x);
        HashMap hashMap = new HashMap();
        this.f25205d0 = hashMap;
        hashMap.put(c12066a, this.f25198W);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(R.id.mr_group_expand_collapse);
        this.f25178C = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.f25034u = new ViewOnClickListenerC6264n(this, 1);
        this.f25229w0 = this.f25218q0 ? this.f25231x0 : this.f25233y0;
        this.f25223t0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_animation_duration_ms);
        this.f25225u0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_in_duration_ms);
        this.f25227v0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_out_duration_ms);
        this.f25228w = true;
        m10680u();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f25220s.m19253j(this.f25222t);
        m10677r(null);
        this.f25230x = false;
        super.onDetachedFromWindow();
    }

    @Override // p303j.DialogInterfaceC8864h, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (i8 != 25 && i8 != 24) {
            return super.onKeyDown(i8, keyEvent);
        }
        if (this.f25187L || !this.f25218q0) {
            this.f25224u.m19234k(i8 == 25 ? -1 : 1);
        }
        return true;
    }

    @Override // p303j.DialogInterfaceC8864h, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i8, KeyEvent keyEvent) {
        if (i8 == 25 || i8 == 24) {
            return true;
        }
        return super.onKeyUp(i8, keyEvent);
    }

    /* renamed from: p */
    public final boolean m10676p() {
        C12066A c12066a = this.f25224u;
        return c12066a.m19228e() && Collections.unmodifiableList(c12066a.f50927u).size() > 1;
    }

    /* renamed from: r */
    public final void m10677r(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        PlaybackStateCompat mo9966b;
        C2770w c2770w = this.f25206e0;
        C6266p c6266p = this.f25207f0;
        if (c2770w != null) {
            c2770w.m5043J(c6266p);
            this.f25206e0 = null;
        }
        if (mediaSessionCompat$Token != null && this.f25230x) {
            C2770w c2770w2 = new C2770w(this.f25226v, mediaSessionCompat$Token);
            this.f25206e0 = c2770w2;
            c2770w2.m5042G(c6266p);
            MediaMetadata metadata = ((C6044h) this.f25206e0.f9798n).f24090a.getMetadata();
            if (metadata != null) {
                C10825e c10825e = MediaMetadataCompat.f24034p;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.f24039n = metadata;
            } else {
                mediaMetadataCompat = null;
            }
            this.f25209h0 = mediaMetadataCompat == null ? null : mediaMetadataCompat.m9890a();
            C6044h c6044h = (C6044h) this.f25206e0.f9798n;
            MediaSessionCompat$Token mediaSessionCompat$Token2 = c6044h.f24094e;
            if (mediaSessionCompat$Token2.m9952a() != null) {
                try {
                    mo9966b = mediaSessionCompat$Token2.m9952a().mo9966b();
                } catch (RemoteException e3) {
                    Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e3);
                }
                this.f25208g0 = mo9966b;
                m10679t();
                m10678s(false);
            }
            PlaybackState playbackState = c6044h.f24090a.getPlaybackState();
            mo9966b = playbackState != null ? PlaybackStateCompat.m9955a(playbackState) : null;
            this.f25208g0 = mo9966b;
            m10679t();
            m10678s(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014c  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10678s(boolean z8) {
        boolean z9;
        boolean z10;
        PlaybackStateCompat playbackStateCompat;
        int i8;
        int i9;
        boolean z11 = true;
        if (this.f25200Y != null) {
            this.f25216o0 = true;
            this.f25217p0 = z8 | this.f25217p0;
            return;
        }
        this.f25216o0 = false;
        this.f25217p0 = false;
        C12066A c12066a = this.f25224u;
        if (!c12066a.m19230g() || c12066a.m19227d()) {
            dismiss();
            return;
        }
        if (this.f25228w) {
            this.f25185J.setText(c12066a.f50910d);
            this.f25234z.setVisibility(c12066a.f50915i ? 0 : 8);
            if (this.f25213l0) {
                Bitmap bitmap = this.f25214m0;
                if (bitmap == null || !bitmap.isRecycled()) {
                    this.f25182G.setImageBitmap(this.f25214m0);
                    this.f25182G.setBackgroundColor(this.f25215n0);
                } else {
                    Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.f25214m0);
                }
                this.f25213l0 = false;
                this.f25214m0 = null;
                this.f25215n0 = 0;
            }
            boolean z12 = this.f25187L;
            if (z12 || !m10676p()) {
                if ((!this.f25218q0 || z12) && this.f25186K) {
                    if (((!c12066a.m19228e() || C12068C.m19249h()) ? c12066a.f50920n : 0) == 1) {
                        if (this.f25190O.getVisibility() == 8) {
                            this.f25190O.setVisibility(0);
                            this.f25198W.setMax(c12066a.f50922p);
                            this.f25198W.setProgress(c12066a.f50921o);
                            this.f25178C.setVisibility(m10676p() ? 0 : 8);
                        }
                    }
                }
                this.f25190O.setVisibility(8);
            } else {
                this.f25190O.setVisibility(8);
                this.f25218q0 = true;
                this.f25192Q.setVisibility(0);
                this.f25229w0 = this.f25218q0 ? this.f25231x0 : this.f25233y0;
                m10681v(false);
            }
            if (m10671k()) {
                MediaDescriptionCompat mediaDescriptionCompat = this.f25209h0;
                CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f24026n;
                boolean isEmpty = TextUtils.isEmpty(charSequence);
                MediaDescriptionCompat mediaDescriptionCompat2 = this.f25209h0;
                CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f24027o : null;
                boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
                if (c12066a.f50923q != -1) {
                    this.f25183H.setText(R.string.mr_controller_casting_screen);
                } else {
                    PlaybackStateCompat playbackStateCompat2 = this.f25208g0;
                    if (playbackStateCompat2 == null || playbackStateCompat2.f24065m == 0) {
                        this.f25183H.setText(R.string.mr_controller_no_media_selected);
                    } else if (isEmpty && isEmpty2) {
                        this.f25183H.setText(R.string.mr_controller_no_info_available);
                    } else {
                        if (isEmpty) {
                            z9 = false;
                        } else {
                            this.f25183H.setText(charSequence);
                            z9 = true;
                        }
                        if (!isEmpty2) {
                            this.f25184I.setText(charSequence2);
                            z10 = true;
                            this.f25183H.setVisibility(z9 ? 0 : 8);
                            this.f25184I.setVisibility(z10 ? 0 : 8);
                            playbackStateCompat = this.f25208g0;
                            if (playbackStateCompat != null) {
                                int i10 = playbackStateCompat.f24065m;
                                boolean z13 = i10 == 6 || i10 == 3;
                                Context context = this.f25177B.getContext();
                                if (z13 && (this.f25208g0.f24069q & 514) != 0) {
                                    i8 = R.attr.mediaRoutePauseDrawable;
                                    i9 = R.string.mr_controller_pause;
                                } else if (z13 && (this.f25208g0.f24069q & 1) != 0) {
                                    i8 = R.attr.mediaRouteStopDrawable;
                                    i9 = R.string.mr_controller_stop;
                                } else if (z13 || (this.f25208g0.f24069q & 516) == 0) {
                                    z11 = false;
                                    i8 = 0;
                                    i9 = 0;
                                } else {
                                    i8 = R.attr.mediaRoutePlayDrawable;
                                    i9 = R.string.mr_controller_play;
                                }
                                this.f25177B.setVisibility(z11 ? 0 : 8);
                                if (z11) {
                                    this.f25177B.setImageResource(AbstractC4881d.m8073G(context, i8));
                                    this.f25177B.setContentDescription(context.getResources().getText(i9));
                                }
                            }
                        }
                        z10 = false;
                        this.f25183H.setVisibility(z9 ? 0 : 8);
                        this.f25184I.setVisibility(z10 ? 0 : 8);
                        playbackStateCompat = this.f25208g0;
                        if (playbackStateCompat != null) {
                        }
                    }
                }
                z9 = true;
                z10 = false;
                this.f25183H.setVisibility(z9 ? 0 : 8);
                this.f25184I.setVisibility(z10 ? 0 : 8);
                playbackStateCompat = this.f25208g0;
                if (playbackStateCompat != null) {
                }
            }
            m10681v(z8);
        }
    }

    /* renamed from: t */
    public final void m10679t() {
        MediaDescriptionCompat mediaDescriptionCompat = this.f25209h0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f24029q;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.f24030r : null;
        AsyncTaskC6265o asyncTaskC6265o = this.f25210i0;
        Bitmap bitmap2 = asyncTaskC6265o == null ? this.f25211j0 : asyncTaskC6265o.f25160a;
        Uri uri2 = asyncTaskC6265o == null ? this.f25212k0 : asyncTaskC6265o.f25161b;
        if (bitmap2 == bitmap) {
            if (bitmap2 != null) {
                return;
            }
            if (uri2 != null && uri2.equals(uri)) {
                return;
            }
            if (uri2 == null && uri == null) {
                return;
            }
        }
        if (!m10676p() || this.f25187L) {
            AsyncTaskC6265o asyncTaskC6265o2 = this.f25210i0;
            if (asyncTaskC6265o2 != null) {
                asyncTaskC6265o2.cancel(true);
            }
            AsyncTaskC6265o asyncTaskC6265o3 = new AsyncTaskC6265o(this);
            this.f25210i0 = asyncTaskC6265o3;
            asyncTaskC6265o3.execute(new Void[0]);
        }
    }

    /* renamed from: u */
    public final void m10680u() {
        Context context = this.f25226v;
        int m7945p = AbstractC4802a.m7945p(context);
        getWindow().setLayout(m7945p, -2);
        View decorView = getWindow().getDecorView();
        this.f25232y = (m7945p - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.f25201Z = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_icon_size);
        this.f25202a0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_height);
        this.f25203b0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_max_height);
        this.f25211j0 = null;
        this.f25212k0 = null;
        m10679t();
        m10678s(false);
    }

    /* renamed from: v */
    public final void m10681v(boolean z8) {
        this.f25181F.requestLayout();
        this.f25181F.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC6260j(this, z8));
    }

    /* renamed from: w */
    public final void m10682w(boolean z8) {
        int i8 = 0;
        this.f25191P.setVisibility((this.f25190O.getVisibility() == 0 && z8) ? 0 : 8);
        LinearLayout linearLayout = this.f25188M;
        if (this.f25190O.getVisibility() == 8 && !z8) {
            i8 = 8;
        }
        linearLayout.setVisibility(i8);
    }
}
