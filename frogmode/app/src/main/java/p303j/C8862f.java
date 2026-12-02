package p303j;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.frogmode.skeleton.R;
import java.lang.ref.WeakReference;
import p294i.AbstractC7721a;

/* renamed from: j.f */
/* loaded from: classes3.dex */
public final class C8862f {

    /* renamed from: A */
    public final int f37036A;

    /* renamed from: B */
    public final int f37037B;

    /* renamed from: C */
    public final boolean f37038C;

    /* renamed from: D */
    public final HandlerC8860d f37039D;

    /* renamed from: a */
    public final Context f37041a;

    /* renamed from: b */
    public final DialogInterfaceC8864h f37042b;

    /* renamed from: c */
    public final Window f37043c;

    /* renamed from: d */
    public CharSequence f37044d;

    /* renamed from: e */
    public AlertController$RecycleListView f37045e;

    /* renamed from: f */
    public View f37046f;

    /* renamed from: h */
    public Button f37048h;

    /* renamed from: i */
    public CharSequence f37049i;

    /* renamed from: j */
    public Message f37050j;

    /* renamed from: k */
    public Button f37051k;

    /* renamed from: l */
    public CharSequence f37052l;

    /* renamed from: m */
    public Message f37053m;

    /* renamed from: n */
    public Button f37054n;

    /* renamed from: o */
    public CharSequence f37055o;

    /* renamed from: p */
    public Message f37056p;

    /* renamed from: q */
    public NestedScrollView f37057q;

    /* renamed from: r */
    public Drawable f37058r;

    /* renamed from: s */
    public ImageView f37059s;

    /* renamed from: t */
    public TextView f37060t;

    /* renamed from: u */
    public TextView f37061u;

    /* renamed from: v */
    public View f37062v;

    /* renamed from: w */
    public ListAdapter f37063w;

    /* renamed from: y */
    public final int f37065y;

    /* renamed from: z */
    public final int f37066z;

    /* renamed from: g */
    public boolean f37047g = false;

    /* renamed from: x */
    public int f37064x = -1;

    /* renamed from: E */
    public final ViewOnClickListenerC8857a f37040E = new ViewOnClickListenerC8857a(0, this);

    public C8862f(Context context, DialogInterfaceC8864h dialogInterfaceC8864h, Window window) {
        this.f37041a = context;
        this.f37042b = dialogInterfaceC8864h;
        this.f37043c = window;
        HandlerC8860d handlerC8860d = new HandlerC8860d();
        handlerC8860d.f37035b = new WeakReference(dialogInterfaceC8864h);
        this.f37039D = handlerC8860d;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC7721a.f31571e, R.attr.alertDialogStyle, 0);
        this.f37065y = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f37066z = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.f37036A = obtainStyledAttributes.getResourceId(7, 0);
        this.f37037B = obtainStyledAttributes.getResourceId(3, 0);
        this.f37038C = obtainStyledAttributes.getBoolean(6, true);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        dialogInterfaceC8864h.m14741e().mo14703c(1);
    }

    /* renamed from: a */
    public static boolean m14696a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m14696a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static void m14697b(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    /* renamed from: c */
    public static ViewGroup m14698c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: d */
    public final void m14699d(int i8, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message obtainMessage = onClickListener != null ? this.f37039D.obtainMessage(i8, onClickListener) : null;
        if (i8 == -3) {
            this.f37055o = charSequence;
            this.f37056p = obtainMessage;
        } else if (i8 == -2) {
            this.f37052l = charSequence;
            this.f37053m = obtainMessage;
        } else {
            if (i8 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f37049i = charSequence;
            this.f37050j = obtainMessage;
        }
    }
}
