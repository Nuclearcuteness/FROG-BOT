package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.C6044h;
import android.support.v4.media.session.HandlerC6053q;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p095L.C2770w;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p303j.AbstractDialogC8879w;
import p304j$.util.Objects;
import p316k1.AbstractC8970b;
import p384s.C10825e;
import p419w3.C11728C;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12100l;
import p436y3.C12104p;
import p436y3.C12114z;

/* renamed from: androidx.mediarouter.app.N */
/* loaded from: classes3.dex */
public final class DialogC6247N extends AbstractDialogC8879w {

    /* renamed from: f0 */
    public static final /* synthetic */ int f25040f0 = 0;

    /* renamed from: A */
    public boolean f25041A;

    /* renamed from: B */
    public boolean f25042B;

    /* renamed from: C */
    public long f25043C;

    /* renamed from: D */
    public final HandlerC6053q f25044D;

    /* renamed from: E */
    public RecyclerView f25045E;

    /* renamed from: F */
    public C6245L f25046F;

    /* renamed from: G */
    public C6246M f25047G;

    /* renamed from: H */
    public HashMap f25048H;

    /* renamed from: I */
    public C12066A f25049I;

    /* renamed from: J */
    public HashMap f25050J;

    /* renamed from: K */
    public boolean f25051K;

    /* renamed from: L */
    public boolean f25052L;

    /* renamed from: M */
    public boolean f25053M;

    /* renamed from: N */
    public ImageButton f25054N;

    /* renamed from: O */
    public Button f25055O;

    /* renamed from: P */
    public ImageView f25056P;

    /* renamed from: Q */
    public View f25057Q;

    /* renamed from: R */
    public ImageView f25058R;

    /* renamed from: S */
    public TextView f25059S;

    /* renamed from: T */
    public TextView f25060T;

    /* renamed from: U */
    public String f25061U;

    /* renamed from: V */
    public C2770w f25062V;

    /* renamed from: W */
    public final C6266p f25063W;

    /* renamed from: X */
    public MediaDescriptionCompat f25064X;

    /* renamed from: Y */
    public AsyncTaskC6236C f25065Y;

    /* renamed from: Z */
    public Bitmap f25066Z;

    /* renamed from: a0 */
    public Uri f25067a0;

    /* renamed from: b0 */
    public boolean f25068b0;

    /* renamed from: c0 */
    public Bitmap f25069c0;

    /* renamed from: d0 */
    public int f25070d0;

    /* renamed from: e0 */
    public final boolean f25071e0;

    /* renamed from: r */
    public final C12068C f25072r;

    /* renamed from: s */
    public final C6239F f25073s;

    /* renamed from: t */
    public C12104p f25074t;

    /* renamed from: u */
    public C12066A f25075u;

    /* renamed from: v */
    public final ArrayList f25076v;

    /* renamed from: w */
    public final ArrayList f25077w;

    /* renamed from: x */
    public final ArrayList f25078x;

    /* renamed from: y */
    public final ArrayList f25079y;

    /* renamed from: z */
    public final Context f25080z;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogC6247N(Context context) {
        super(r2, r0 == 0 ? AbstractC4881d.m8071E(r2) : r0);
        ContextThemeWrapper m8108l = AbstractC4881d.m8108l(context, false);
        int m8073G = AbstractC4881d.m8073G(m8108l, R.attr.mediaRouteTheme);
        this.f25074t = C12104p.f51059c;
        this.f25076v = new ArrayList();
        this.f25077w = new ArrayList();
        this.f25078x = new ArrayList();
        this.f25079y = new ArrayList();
        this.f25044D = new HandlerC6053q(3, this);
        Context context2 = getContext();
        this.f25080z = context2;
        this.f25072r = C12068C.m19245d(context2);
        this.f25071e0 = C12068C.m19249h();
        this.f25073s = new C6239F(this, 0);
        this.f25075u = C12068C.m19248g();
        this.f25063W = new C6266p(this, 1);
        m10638k(C12068C.m19246e());
    }

    /* renamed from: i */
    public final void m10636i(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C12066A c12066a = (C12066A) list.get(size);
            if (c12066a.m19227d() || !c12066a.f50913g || !c12066a.m19231h(this.f25074t) || this.f25075u == c12066a) {
                list.remove(size);
            }
        }
    }

    /* renamed from: j */
    public final void m10637j() {
        MediaDescriptionCompat mediaDescriptionCompat = this.f25064X;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f24029q;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.f24030r : null;
        AsyncTaskC6236C asyncTaskC6236C = this.f25065Y;
        Bitmap bitmap2 = asyncTaskC6236C == null ? this.f25066Z : asyncTaskC6236C.f24983a;
        Uri uri2 = asyncTaskC6236C == null ? this.f25067a0 : asyncTaskC6236C.f24984b;
        if (bitmap2 != bitmap || (bitmap2 == null && !Objects.equals(uri2, uri))) {
            AsyncTaskC6236C asyncTaskC6236C2 = this.f25065Y;
            if (asyncTaskC6236C2 != null) {
                asyncTaskC6236C2.cancel(true);
            }
            AsyncTaskC6236C asyncTaskC6236C3 = new AsyncTaskC6236C(this);
            this.f25065Y = asyncTaskC6236C3;
            asyncTaskC6236C3.execute(new Void[0]);
        }
    }

    /* renamed from: k */
    public final void m10638k(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        C2770w c2770w = this.f25062V;
        C6266p c6266p = this.f25063W;
        if (c2770w != null) {
            c2770w.m5043J(c6266p);
            this.f25062V = null;
        }
        if (mediaSessionCompat$Token != null && this.f25042B) {
            C2770w c2770w2 = new C2770w(this.f25080z, mediaSessionCompat$Token);
            this.f25062V = c2770w2;
            c2770w2.m5042G(c6266p);
            MediaMetadata metadata = ((C6044h) this.f25062V.f9798n).f24090a.getMetadata();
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
            this.f25064X = mediaMetadataCompat != null ? mediaMetadataCompat.m9890a() : null;
            m10637j();
            m10641n();
        }
    }

    /* renamed from: l */
    public final void m10639l(C12104p c12104p) {
        if (c12104p == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f25074t.equals(c12104p)) {
            return;
        }
        this.f25074t = c12104p;
        if (this.f25042B) {
            C12068C c12068c = this.f25072r;
            C6239F c6239f = this.f25073s;
            c12068c.m19253j(c6239f);
            c12068c.m19252a(c12104p, c6239f, 1);
            m10642o();
        }
    }

    /* renamed from: m */
    public final void m10640m() {
        Context context = this.f25080z;
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : AbstractC4802a.m7945p(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        this.f25066Z = null;
        this.f25067a0 = null;
        m10637j();
        m10641n();
        m10643p();
    }

    /* renamed from: n */
    public final void m10641n() {
        Bitmap bitmap;
        if ((this.f25049I != null || this.f25051K) ? true : !this.f25041A) {
            this.f25053M = true;
            return;
        }
        this.f25053M = false;
        if (!this.f25075u.m19230g() || this.f25075u.m19227d()) {
            dismiss();
        }
        if (!this.f25068b0 || (((bitmap = this.f25069c0) != null && bitmap.isRecycled()) || this.f25069c0 == null)) {
            Bitmap bitmap2 = this.f25069c0;
            if (bitmap2 != null && bitmap2.isRecycled()) {
                Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.f25069c0);
            }
            this.f25058R.setVisibility(8);
            this.f25057Q.setVisibility(8);
            this.f25056P.setImageBitmap(null);
        } else {
            this.f25058R.setVisibility(0);
            this.f25058R.setImageBitmap(this.f25069c0);
            this.f25058R.setBackgroundColor(this.f25070d0);
            this.f25057Q.setVisibility(0);
            Bitmap bitmap3 = this.f25069c0;
            RenderScript create = RenderScript.create(this.f25080z);
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap3);
            Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            create2.setRadius(10.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createTyped);
            Bitmap copy = bitmap3.copy(bitmap3.getConfig(), true);
            createTyped.copyTo(copy);
            createFromBitmap.destroy();
            createTyped.destroy();
            create2.destroy();
            create.destroy();
            this.f25056P.setImageBitmap(copy);
        }
        this.f25068b0 = false;
        this.f25069c0 = null;
        this.f25070d0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.f25064X;
        CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f24026n;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.f25064X;
        CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f24027o : null;
        boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
        if (isEmpty) {
            this.f25059S.setText(this.f25061U);
        } else {
            this.f25059S.setText(charSequence);
        }
        if (isEmpty2) {
            this.f25060T.setVisibility(8);
        } else {
            this.f25060T.setText(charSequence2);
            this.f25060T.setVisibility(0);
        }
    }

    /* renamed from: o */
    public final void m10642o() {
        ArrayList arrayList = this.f25076v;
        arrayList.clear();
        ArrayList arrayList2 = this.f25077w;
        arrayList2.clear();
        ArrayList arrayList3 = this.f25078x;
        arrayList3.clear();
        arrayList.addAll(Collections.unmodifiableList(this.f25075u.f50927u));
        C12114z c12114z = this.f25075u.f50907a;
        c12114z.getClass();
        C12068C.m19243b();
        for (C12066A c12066a : Collections.unmodifiableList(c12114z.f51117b)) {
            C11728C m19225b = this.f25075u.m19225b(c12066a);
            if (m19225b != null) {
                C12100l c12100l = (C12100l) m19225b.f49597n;
                if (c12100l != null && c12100l.f51044d) {
                    arrayList2.add(c12066a);
                }
                if (c12100l != null && c12100l.f51045e) {
                    arrayList3.add(c12066a);
                }
            }
        }
        m10636i(arrayList2);
        m10636i(arrayList3);
        C6254d c6254d = C6254d.f25122p;
        Collections.sort(arrayList, c6254d);
        Collections.sort(arrayList2, c6254d);
        Collections.sort(arrayList3, c6254d);
        this.f25046F.m10633i();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25042B = true;
        this.f25072r.m19252a(this.f25074t, this.f25073s, 1);
        m10642o();
        m10638k(C12068C.m19246e());
    }

    @Override // p303j.AbstractDialogC8879w, p251d.DialogC6804n, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_cast_dialog);
        Context context = this.f25080z;
        getWindow().getDecorView().setBackgroundColor(AbstractC8970b.m15037v(context, AbstractC4881d.m8079M(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_cast_close_button);
        this.f25054N = imageButton;
        imageButton.setColorFilter(-1);
        this.f25054N.setOnClickListener(new ViewOnClickListenerC6235B(this, 0));
        Button button = (Button) findViewById(R.id.mr_cast_stop_button);
        this.f25055O = button;
        button.setTextColor(-1);
        this.f25055O.setOnClickListener(new ViewOnClickListenerC6235B(this, 1));
        this.f25046F = new C6245L(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_cast_list);
        this.f25045E = recyclerView;
        recyclerView.setAdapter(this.f25046F);
        this.f25045E.setLayoutManager(new LinearLayoutManager());
        this.f25047G = new C6246M(this);
        this.f25048H = new HashMap();
        this.f25050J = new HashMap();
        this.f25056P = (ImageView) findViewById(R.id.mr_cast_meta_background);
        this.f25057Q = findViewById(R.id.mr_cast_meta_black_scrim);
        this.f25058R = (ImageView) findViewById(R.id.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(R.id.mr_cast_meta_title);
        this.f25059S = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(R.id.mr_cast_meta_subtitle);
        this.f25060T = textView2;
        textView2.setTextColor(-1);
        this.f25061U = context.getResources().getString(R.string.mr_cast_dialog_title_view_placeholder);
        this.f25041A = true;
        m10640m();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25042B = false;
        this.f25072r.m19253j(this.f25073s);
        this.f25044D.removeCallbacksAndMessages(null);
        m10638k(null);
    }

    /* renamed from: p */
    public final void m10643p() {
        if (this.f25042B) {
            if (SystemClock.uptimeMillis() - this.f25043C < 300) {
                HandlerC6053q handlerC6053q = this.f25044D;
                handlerC6053q.removeMessages(1);
                handlerC6053q.sendEmptyMessageAtTime(1, this.f25043C + 300);
                return;
            }
            if ((this.f25049I != null || this.f25051K) ? true : !this.f25041A) {
                this.f25052L = true;
                return;
            }
            this.f25052L = false;
            if (!this.f25075u.m19230g() || this.f25075u.m19227d()) {
                dismiss();
            }
            this.f25043C = SystemClock.uptimeMillis();
            this.f25046F.m10632h();
        }
    }

    /* renamed from: q */
    public final void m10644q() {
        if (this.f25052L) {
            m10643p();
        }
        if (this.f25053M) {
            m10641n();
        }
    }
}
