package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.SpecialEffectsController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class DefaultSpecialEffectsController extends SpecialEffectsController {
    DefaultSpecialEffectsController(ViewGroup container) {
        super(container);
    }

    void executeOperations(List list, boolean isPop) {
        Iterator it = list.iterator();
        SpecialEffectsController.Operation firstOut = null;
        SpecialEffectsController.Operation lastIn = null;
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
            SpecialEffectsController.Operation.State currentState = SpecialEffectsController.Operation.State.from(operation.getFragment().mView);
            switch (operation.getFinalState()) {
                case GONE:
                case INVISIBLE:
                case REMOVED:
                    if (currentState == SpecialEffectsController.Operation.State.VISIBLE && firstOut == null) {
                        firstOut = operation;
                        break;
                    }
                    break;
                case VISIBLE:
                    if (currentState == SpecialEffectsController.Operation.State.VISIBLE) {
                        break;
                    } else {
                        lastIn = operation;
                        break;
                    }
            }
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Executing operations from " + firstOut + " to " + lastIn);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        syncAnimations(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) it2.next();
            CancellationSignal animCancellationSignal = new CancellationSignal();
            operation2.markStartedSpecialEffect(animCancellationSignal);
            arrayList.add(new AnimationInfo(operation2, animCancellationSignal, isPop));
            CancellationSignal transitionCancellationSignal = new CancellationSignal();
            operation2.markStartedSpecialEffect(transitionCancellationSignal);
            arrayList2.add(new TransitionInfo(operation2, transitionCancellationSignal, isPop, !isPop ? operation2 != lastIn : operation2 != firstOut));
            operation2.addCompletionListener(new 1(arrayList3, operation2));
        }
        Map<SpecialEffectsController.Operation, Boolean> startedTransitions = startTransitions(arrayList2, arrayList3, isPop, firstOut, lastIn);
        boolean startedAnyTransition = startedTransitions.containsValue(true);
        startAnimations(arrayList, arrayList3, startedAnyTransition, startedTransitions);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            applyContainerChanges((SpecialEffectsController.Operation) it3.next());
        }
        arrayList3.clear();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + firstOut + " to " + lastIn);
        }
    }

    class 1 implements Runnable {
        final /* synthetic */ List val$awaitingContainerChanges;
        final /* synthetic */ SpecialEffectsController.Operation val$operation;

        1(List list, SpecialEffectsController.Operation operation) {
            this.val$awaitingContainerChanges = list;
            this.val$operation = operation;
        }

        public void run() {
            if (this.val$awaitingContainerChanges.contains(this.val$operation)) {
                this.val$awaitingContainerChanges.remove(this.val$operation);
                DefaultSpecialEffectsController.this.applyContainerChanges(this.val$operation);
            }
        }
    }

    private void syncAnimations(List list) {
        Fragment lastOpFragment = ((SpecialEffectsController.Operation) list.get(list.size() - 1)).getFragment();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
            operation.getFragment().mAnimationInfo.mEnterAnim = lastOpFragment.mAnimationInfo.mEnterAnim;
            operation.getFragment().mAnimationInfo.mExitAnim = lastOpFragment.mAnimationInfo.mExitAnim;
            operation.getFragment().mAnimationInfo.mPopEnterAnim = lastOpFragment.mAnimationInfo.mPopEnterAnim;
            operation.getFragment().mAnimationInfo.mPopExitAnim = lastOpFragment.mAnimationInfo.mPopExitAnim;
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x001d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void startAnimations(java.util.List r24, java.util.List r25, boolean r26, java.util.Map r27) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController.startAnimations(java.util.List, java.util.List, boolean, java.util.Map):void");
    }

    class 2 extends AnimatorListenerAdapter {
        final /* synthetic */ AnimationInfo val$animationInfo;
        final /* synthetic */ ViewGroup val$container;
        final /* synthetic */ boolean val$isHideOperation;
        final /* synthetic */ SpecialEffectsController.Operation val$operation;
        final /* synthetic */ View val$viewToAnimate;

        2(ViewGroup viewGroup, View view, boolean z, SpecialEffectsController.Operation operation, AnimationInfo animationInfo) {
            this.val$container = viewGroup;
            this.val$viewToAnimate = view;
            this.val$isHideOperation = z;
            this.val$operation = operation;
            this.val$animationInfo = animationInfo;
        }

        public void onAnimationEnd(Animator anim) {
            this.val$container.endViewTransition(this.val$viewToAnimate);
            if (this.val$isHideOperation) {
                this.val$operation.getFinalState().applyState(this.val$viewToAnimate);
            }
            this.val$animationInfo.completeSpecialEffect();
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.val$operation + " has ended.");
            }
        }
    }

    class 3 implements CancellationSignal.OnCancelListener {
        final /* synthetic */ Animator val$animator;
        final /* synthetic */ SpecialEffectsController.Operation val$operation;

        3(Animator animator, SpecialEffectsController.Operation operation) {
            this.val$animator = animator;
            this.val$operation = operation;
        }

        public void onCancel() {
            this.val$animator.end();
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.val$operation + " has been canceled.");
            }
        }
    }

    class 4 implements Animation.AnimationListener {
        final /* synthetic */ AnimationInfo val$animationInfo;
        final /* synthetic */ ViewGroup val$container;
        final /* synthetic */ SpecialEffectsController.Operation val$operation;
        final /* synthetic */ View val$viewToAnimate;

        4(SpecialEffectsController.Operation operation, ViewGroup viewGroup, View view, AnimationInfo animationInfo) {
            this.val$operation = operation;
            this.val$container = viewGroup;
            this.val$viewToAnimate = view;
            this.val$animationInfo = animationInfo;
        }

        public void onAnimationStart(Animation animation) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.val$operation + " has reached onAnimationStart.");
            }
        }

        class 1 implements Runnable {
            1() {
            }

            public void run() {
                4.this.val$container.endViewTransition(4.this.val$viewToAnimate);
                4.this.val$animationInfo.completeSpecialEffect();
            }
        }

        public void onAnimationEnd(Animation animation) {
            this.val$container.post(new 1());
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.val$operation + " has ended.");
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }
    }

    class 5 implements CancellationSignal.OnCancelListener {
        final /* synthetic */ AnimationInfo val$animationInfo;
        final /* synthetic */ ViewGroup val$container;
        final /* synthetic */ SpecialEffectsController.Operation val$operation;
        final /* synthetic */ View val$viewToAnimate;

        5(View view, ViewGroup viewGroup, AnimationInfo animationInfo, SpecialEffectsController.Operation operation) {
            this.val$viewToAnimate = view;
            this.val$container = viewGroup;
            this.val$animationInfo = animationInfo;
            this.val$operation = operation;
        }

        public void onCancel() {
            this.val$viewToAnimate.clearAnimation();
            this.val$container.endViewTransition(this.val$viewToAnimate);
            this.val$animationInfo.completeSpecialEffect();
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.val$operation + " has been cancelled.");
            }
        }
    }

    private Map startTransitions(List list, List list2, boolean isPop, SpecialEffectsController.Operation firstOut, SpecialEffectsController.Operation lastIn) {
        String str;
        Iterator it;
        Object mergedNonOverlappingTransition;
        ArrayList<View> sharedElementFirstOutViews;
        View nonExistentView;
        String str2;
        ArrayList<View> sharedElementLastInViews;
        Object transition;
        View firstOutEpicenterView;
        Rect lastInEpicenterRect;
        ArrayMap<String, String> sharedElementNameMapping;
        ArrayList<View> sharedElementFirstOutViews2;
        Rect lastInEpicenterRect2;
        View nonExistentView2;
        SpecialEffectsController.Operation operation;
        FragmentTransitionImpl transitionImpl;
        ArrayList<View> sharedElementLastInViews2;
        SpecialEffectsController.Operation operation2;
        Map<SpecialEffectsController.Operation, Boolean> startedTransitions;
        View firstOutEpicenterView2;
        SharedElementCallback exitingCallback;
        SharedElementCallback exitingCallback2;
        Collection exitingNames;
        SharedElementCallback exitingCallback3;
        SharedElementCallback enteringCallback;
        Collection exitingNames2;
        SharedElementCallback exitingCallback4;
        boolean z = isPop;
        SpecialEffectsController.Operation operation3 = firstOut;
        SpecialEffectsController.Operation operation4 = lastIn;
        Map<SpecialEffectsController.Operation, Boolean> startedTransitions2 = new HashMap<>();
        Iterator it2 = list.iterator();
        FragmentTransitionImpl transitionImpl2 = null;
        while (it2.hasNext()) {
            TransitionInfo transitionInfo = (TransitionInfo) it2.next();
            if (!transitionInfo.isVisibilityUnchanged()) {
                FragmentTransitionImpl handlingImpl = transitionInfo.getHandlingImpl();
                if (transitionImpl2 == null) {
                    transitionImpl2 = handlingImpl;
                } else if (handlingImpl != null && transitionImpl2 != handlingImpl) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + transitionInfo.getOperation().getFragment() + " returned Transition " + transitionInfo.getTransition() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (transitionImpl2 == null) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                TransitionInfo transitionInfo2 = (TransitionInfo) it3.next();
                startedTransitions2.put(transitionInfo2.getOperation(), false);
                transitionInfo2.completeSpecialEffect();
            }
            return startedTransitions2;
        }
        View nonExistentView3 = new View(getContainer().getContext());
        Object sharedElementTransition = null;
        Rect lastInEpicenterRect3 = new Rect();
        ArrayList<View> sharedElementFirstOutViews3 = new ArrayList<>();
        ArrayList<View> sharedElementLastInViews3 = new ArrayList<>();
        ArrayMap<String, String> sharedElementNameMapping2 = new ArrayMap();
        Iterator it4 = list.iterator();
        View firstOutEpicenterView3 = null;
        boolean hasLastInEpicenter = false;
        while (true) {
            str = "FragmentManager";
            if (!it4.hasNext()) {
                break;
            }
            TransitionInfo transitionInfo3 = (TransitionInfo) it4.next();
            boolean hasSharedElementTransition = transitionInfo3.hasSharedElementTransition();
            if (hasSharedElementTransition && operation3 != null && operation4 != null) {
                Object sharedElementTransition2 = transitionImpl2.wrapTransitionInSet(transitionImpl2.cloneTransition(transitionInfo3.getSharedElementTransition()));
                Collection exitingNames3 = lastIn.getFragment().getSharedElementSourceNames();
                ArrayList<String> firstOutSourceNames = firstOut.getFragment().getSharedElementSourceNames();
                Map<SpecialEffectsController.Operation, Boolean> startedTransitions3 = startedTransitions2;
                ArrayList<String> firstOutTargetNames = firstOut.getFragment().getSharedElementTargetNames();
                int index = 0;
                while (true) {
                    firstOutEpicenterView2 = firstOutEpicenterView3;
                    if (index >= firstOutTargetNames.size()) {
                        break;
                    }
                    int nameIndex = exitingNames3.indexOf(firstOutTargetNames.get(index));
                    ArrayList<String> firstOutTargetNames2 = firstOutTargetNames;
                    if (nameIndex != -1) {
                        exitingNames3.set(nameIndex, (String) firstOutSourceNames.get(index));
                    }
                    index++;
                    firstOutEpicenterView3 = firstOutEpicenterView2;
                    firstOutTargetNames = firstOutTargetNames2;
                }
                Collection enteringNames = lastIn.getFragment().getSharedElementTargetNames();
                if (!z) {
                    SharedElementCallback exitingCallback5 = firstOut.getFragment().getExitTransitionCallback();
                    exitingCallback = exitingCallback5;
                    exitingCallback2 = lastIn.getFragment().getEnterTransitionCallback();
                } else {
                    SharedElementCallback exitingCallback6 = firstOut.getFragment().getEnterTransitionCallback();
                    exitingCallback = exitingCallback6;
                    exitingCallback2 = lastIn.getFragment().getExitTransitionCallback();
                }
                View nonExistentView4 = nonExistentView3;
                int numSharedElements = exitingNames3.size();
                int i = 0;
                while (i < numSharedElements) {
                    int numSharedElements2 = numSharedElements;
                    String exitingName = (String) exitingNames3.get(i);
                    Rect lastInEpicenterRect4 = lastInEpicenterRect3;
                    String enteringName = (String) enteringNames.get(i);
                    sharedElementNameMapping2.put(exitingName, enteringName);
                    i++;
                    numSharedElements = numSharedElements2;
                    lastInEpicenterRect3 = lastInEpicenterRect4;
                }
                Rect lastInEpicenterRect5 = lastInEpicenterRect3;
                if (FragmentManager.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    for (Iterator it5 = enteringNames.iterator(); it5.hasNext(); it5 = it5) {
                        Log.v("FragmentManager", "Name: " + ((String) it5.next()));
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator it6 = exitingNames3.iterator(); it6.hasNext(); it6 = it6) {
                        Log.v("FragmentManager", "Name: " + ((String) it6.next()));
                    }
                }
                ArrayMap firstOutViews = new ArrayMap();
                findNamedViews(firstOutViews, firstOut.getFragment().mView);
                firstOutViews.retainAll(exitingNames3);
                if (exitingCallback != null) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + operation3);
                    }
                    exitingCallback.onMapSharedElements(exitingNames3, firstOutViews);
                    int i2 = exitingNames3.size() - 1;
                    while (i2 >= 0) {
                        String name = (String) exitingNames3.get(i2);
                        View view = (View) firstOutViews.get(name);
                        if (view == null) {
                            sharedElementNameMapping2.remove(name);
                            exitingNames2 = exitingNames3;
                            exitingCallback4 = exitingCallback;
                        } else {
                            exitingNames2 = exitingNames3;
                            if (name.equals(ViewCompat.getTransitionName(view))) {
                                exitingCallback4 = exitingCallback;
                            } else {
                                String targetValue = (String) sharedElementNameMapping2.remove(name);
                                exitingCallback4 = exitingCallback;
                                SharedElementCallback exitingCallback7 = ViewCompat.getTransitionName(view);
                                sharedElementNameMapping2.put(exitingCallback7, targetValue);
                            }
                        }
                        i2--;
                        exitingNames3 = exitingNames2;
                        exitingCallback = exitingCallback4;
                    }
                    exitingNames = exitingNames3;
                    exitingCallback3 = exitingCallback;
                } else {
                    exitingNames = exitingNames3;
                    exitingCallback3 = exitingCallback;
                    sharedElementNameMapping2.retainAll(firstOutViews.keySet());
                }
                ArrayMap lastInViews = new ArrayMap();
                findNamedViews(lastInViews, lastIn.getFragment().mView);
                lastInViews.retainAll(enteringNames);
                lastInViews.retainAll(sharedElementNameMapping2.values());
                if (exitingCallback2 != null) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + operation4);
                    }
                    exitingCallback2.onMapSharedElements(enteringNames, lastInViews);
                    int i3 = enteringNames.size() - 1;
                    while (i3 >= 0) {
                        String name2 = (String) enteringNames.get(i3);
                        View view2 = (View) lastInViews.get(name2);
                        if (view2 == null) {
                            String key = FragmentTransition.findKeyForValue(sharedElementNameMapping2, name2);
                            if (key != null) {
                                sharedElementNameMapping2.remove(key);
                            }
                            enteringCallback = exitingCallback2;
                        } else if (name2.equals(ViewCompat.getTransitionName(view2))) {
                            enteringCallback = exitingCallback2;
                        } else {
                            String key2 = FragmentTransition.findKeyForValue(sharedElementNameMapping2, name2);
                            if (key2 == null) {
                                enteringCallback = exitingCallback2;
                            } else {
                                enteringCallback = exitingCallback2;
                                SharedElementCallback enteringCallback2 = ViewCompat.getTransitionName(view2);
                                sharedElementNameMapping2.put(key2, enteringCallback2);
                            }
                        }
                        i3--;
                        exitingCallback2 = enteringCallback;
                    }
                } else {
                    FragmentTransition.retainValues(sharedElementNameMapping2, lastInViews);
                }
                retainMatchingViews(firstOutViews, sharedElementNameMapping2.keySet());
                retainMatchingViews(lastInViews, sharedElementNameMapping2.values());
                if (sharedElementNameMapping2.isEmpty()) {
                    sharedElementTransition = null;
                    sharedElementFirstOutViews3.clear();
                    sharedElementLastInViews3.clear();
                    sharedElementNameMapping = sharedElementNameMapping2;
                    operation = operation4;
                    sharedElementFirstOutViews2 = sharedElementFirstOutViews3;
                    transitionImpl = transitionImpl2;
                    firstOutEpicenterView3 = firstOutEpicenterView2;
                    nonExistentView2 = nonExistentView4;
                    lastInEpicenterRect2 = lastInEpicenterRect5;
                    sharedElementLastInViews2 = sharedElementLastInViews3;
                    operation2 = operation3;
                    startedTransitions = startedTransitions3;
                } else {
                    FragmentTransition.callSharedElementStartEnd(lastIn.getFragment(), firstOut.getFragment(), z, firstOutViews, true);
                    sharedElementNameMapping = sharedElementNameMapping2;
                    ArrayList<View> sharedElementLastInViews4 = sharedElementLastInViews3;
                    OneShotPreDrawListener.add(getContainer(), new 6(lastIn, firstOut, isPop, lastInViews));
                    sharedElementFirstOutViews3.addAll(firstOutViews.values());
                    if (exitingNames.isEmpty()) {
                        firstOutEpicenterView3 = firstOutEpicenterView2;
                    } else {
                        Object epicenterViewName = (String) exitingNames.get(0);
                        firstOutEpicenterView3 = (View) firstOutViews.get(epicenterViewName);
                        transitionImpl2.setEpicenter(sharedElementTransition2, firstOutEpicenterView3);
                    }
                    sharedElementLastInViews4.addAll(lastInViews.values());
                    if (enteringNames.isEmpty()) {
                        lastInEpicenterRect2 = lastInEpicenterRect5;
                    } else {
                        Object epicenterViewName2 = (String) enteringNames.get(0);
                        View lastInEpicenterView = (View) lastInViews.get(epicenterViewName2);
                        if (lastInEpicenterView == null) {
                            lastInEpicenterRect2 = lastInEpicenterRect5;
                        } else {
                            hasLastInEpicenter = true;
                            FragmentTransitionImpl impl = transitionImpl2;
                            lastInEpicenterRect2 = lastInEpicenterRect5;
                            OneShotPreDrawListener.add(getContainer(), new 7(impl, lastInEpicenterView, lastInEpicenterRect2));
                        }
                    }
                    nonExistentView2 = nonExistentView4;
                    transitionImpl2.setSharedElementTargets(sharedElementTransition2, nonExistentView2, sharedElementFirstOutViews3);
                    sharedElementFirstOutViews2 = sharedElementFirstOutViews3;
                    transitionImpl = transitionImpl2;
                    transitionImpl2.scheduleRemoveTargets(sharedElementTransition2, null, null, null, null, sharedElementTransition2, sharedElementLastInViews4);
                    operation2 = firstOut;
                    sharedElementLastInViews2 = sharedElementLastInViews4;
                    startedTransitions = startedTransitions3;
                    startedTransitions.put(operation2, true);
                    operation = lastIn;
                    startedTransitions.put(operation, true);
                    sharedElementTransition = sharedElementTransition2;
                }
            } else {
                sharedElementNameMapping = sharedElementNameMapping2;
                sharedElementFirstOutViews2 = sharedElementFirstOutViews3;
                lastInEpicenterRect2 = lastInEpicenterRect3;
                nonExistentView2 = nonExistentView3;
                operation = operation4;
                transitionImpl = transitionImpl2;
                sharedElementLastInViews2 = sharedElementLastInViews3;
                operation2 = operation3;
                startedTransitions = startedTransitions2;
                firstOutEpicenterView3 = firstOutEpicenterView3;
            }
            z = isPop;
            lastInEpicenterRect3 = lastInEpicenterRect2;
            startedTransitions2 = startedTransitions;
            sharedElementNameMapping2 = sharedElementNameMapping;
            sharedElementFirstOutViews3 = sharedElementFirstOutViews2;
            operation3 = operation2;
            sharedElementLastInViews3 = sharedElementLastInViews2;
            transitionImpl2 = transitionImpl;
            operation4 = operation;
            nonExistentView3 = nonExistentView2;
        }
        View firstOutEpicenterView4 = firstOutEpicenterView3;
        ArrayMap<String, String> sharedElementNameMapping3 = sharedElementNameMapping2;
        ArrayList<View> sharedElementFirstOutViews4 = sharedElementFirstOutViews3;
        Rect lastInEpicenterRect6 = lastInEpicenterRect3;
        View nonExistentView5 = nonExistentView3;
        boolean z2 = false;
        SpecialEffectsController.Operation operation5 = operation4;
        FragmentTransitionImpl transitionImpl3 = transitionImpl2;
        ArrayList<View> sharedElementLastInViews5 = sharedElementLastInViews3;
        SpecialEffectsController.Operation operation6 = operation3;
        Map<SpecialEffectsController.Operation, Boolean> startedTransitions4 = startedTransitions2;
        ArrayList<View> enteringViews = new ArrayList<>();
        Object mergedTransition = null;
        Object mergedNonOverlappingTransition2 = null;
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            TransitionInfo transitionInfo4 = (TransitionInfo) it7.next();
            if (transitionInfo4.isVisibilityUnchanged()) {
                startedTransitions4.put(transitionInfo4.getOperation(), Boolean.valueOf(z2));
                transitionInfo4.completeSpecialEffect();
            } else {
                Object transition2 = transitionImpl3.cloneTransition(transitionInfo4.getTransition());
                SpecialEffectsController.Operation operation7 = transitionInfo4.getOperation();
                boolean involvedInSharedElementTransition = sharedElementTransition != null && (operation7 == operation6 || operation7 == operation5);
                if (transition2 == null) {
                    if (!involvedInSharedElementTransition) {
                        startedTransitions4.put(operation7, Boolean.valueOf(z2));
                        transitionInfo4.completeSpecialEffect();
                    }
                    lastInEpicenterRect = lastInEpicenterRect6;
                    nonExistentView = nonExistentView5;
                    str2 = str;
                    sharedElementLastInViews = sharedElementLastInViews5;
                    firstOutEpicenterView = firstOutEpicenterView4;
                } else {
                    ArrayList arrayList = new ArrayList();
                    captureTransitioningViews(arrayList, operation7.getFragment().mView);
                    if (!involvedInSharedElementTransition) {
                        sharedElementFirstOutViews = sharedElementFirstOutViews4;
                    } else if (operation7 == operation6) {
                        sharedElementFirstOutViews = sharedElementFirstOutViews4;
                        arrayList.removeAll(sharedElementFirstOutViews);
                    } else {
                        sharedElementFirstOutViews = sharedElementFirstOutViews4;
                        arrayList.removeAll(sharedElementLastInViews5);
                    }
                    if (arrayList.isEmpty()) {
                        transitionImpl3.addTarget(transition2, nonExistentView5);
                        nonExistentView = nonExistentView5;
                        sharedElementFirstOutViews4 = sharedElementFirstOutViews;
                        str2 = str;
                        sharedElementLastInViews = sharedElementLastInViews5;
                        transition = transition2;
                    } else {
                        transitionImpl3.addTargets(transition2, arrayList);
                        nonExistentView = nonExistentView5;
                        str2 = str;
                        sharedElementFirstOutViews4 = sharedElementFirstOutViews;
                        sharedElementLastInViews = sharedElementLastInViews5;
                        transitionImpl3.scheduleRemoveTargets(transition2, transition2, arrayList, null, null, null, null);
                        if (operation7.getFinalState() != SpecialEffectsController.Operation.State.GONE) {
                            operation7 = operation7;
                            transition = transition2;
                            arrayList = arrayList;
                        } else {
                            operation7 = operation7;
                            list2.remove(operation7);
                            arrayList = arrayList;
                            ArrayList<View> transitioningViewsToHide = new ArrayList<>(arrayList);
                            transitioningViewsToHide.remove(operation7.getFragment().mView);
                            transition = transition2;
                            transitionImpl3.scheduleHideFragmentView(transition, operation7.getFragment().mView, transitioningViewsToHide);
                            OneShotPreDrawListener.add(getContainer(), new 8(arrayList));
                        }
                    }
                    if (operation7.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                        enteringViews.addAll(arrayList);
                        if (!hasLastInEpicenter) {
                            firstOutEpicenterView = firstOutEpicenterView4;
                        } else {
                            transitionImpl3.setEpicenter(transition, lastInEpicenterRect6);
                            firstOutEpicenterView = firstOutEpicenterView4;
                        }
                    } else {
                        firstOutEpicenterView = firstOutEpicenterView4;
                        transitionImpl3.setEpicenter(transition, firstOutEpicenterView);
                    }
                    startedTransitions4.put(operation7, true);
                    lastInEpicenterRect = lastInEpicenterRect6;
                    if (transitionInfo4.isOverlapAllowed()) {
                        mergedTransition = transitionImpl3.mergeTransitionsTogether(mergedTransition, transition, null);
                    } else {
                        Object mergedTransition2 = transitionImpl3.mergeTransitionsTogether(mergedNonOverlappingTransition2, transition, null);
                        mergedNonOverlappingTransition2 = mergedTransition2;
                    }
                }
                operation5 = lastIn;
                sharedElementLastInViews5 = sharedElementLastInViews;
                firstOutEpicenterView4 = firstOutEpicenterView;
                lastInEpicenterRect6 = lastInEpicenterRect;
                z2 = false;
                str = str2;
                nonExistentView5 = nonExistentView;
            }
        }
        String str3 = str;
        ArrayList<View> sharedElementLastInViews6 = sharedElementLastInViews5;
        Object mergedTransition3 = transitionImpl3.mergeTransitionsInSequence(mergedTransition, mergedNonOverlappingTransition2, sharedElementTransition);
        if (mergedTransition3 == null) {
            return startedTransitions4;
        }
        Iterator it8 = list.iterator();
        while (it8.hasNext()) {
            TransitionInfo transitionInfo5 = (TransitionInfo) it8.next();
            if (!transitionInfo5.isVisibilityUnchanged()) {
                Object transition3 = transitionInfo5.getTransition();
                SpecialEffectsController.Operation operation8 = transitionInfo5.getOperation();
                boolean involvedInSharedElementTransition2 = sharedElementTransition != null && (operation8 == operation6 || operation8 == lastIn);
                if (transition3 == null && !involvedInSharedElementTransition2) {
                    it = it8;
                    mergedNonOverlappingTransition = mergedNonOverlappingTransition2;
                } else if (!ViewCompat.isLaidOut(getContainer())) {
                    if (!FragmentManager.isLoggingEnabled(2)) {
                        it = it8;
                    } else {
                        it = it8;
                        Log.v(str3, "SpecialEffectsController: Container " + getContainer() + " has not been laid out. Completing operation " + operation8);
                    }
                    transitionInfo5.completeSpecialEffect();
                    mergedNonOverlappingTransition = mergedNonOverlappingTransition2;
                } else {
                    it = it8;
                    mergedNonOverlappingTransition = mergedNonOverlappingTransition2;
                    transitionImpl3.setListenerForTransitionEnd(transitionInfo5.getOperation().getFragment(), mergedTransition3, transitionInfo5.getSignal(), new 9(transitionInfo5, operation8));
                }
                operation6 = firstOut;
                it8 = it;
                mergedNonOverlappingTransition2 = mergedNonOverlappingTransition;
            }
        }
        if (!ViewCompat.isLaidOut(getContainer())) {
            return startedTransitions4;
        }
        FragmentTransition.setViewVisibility(enteringViews, 4);
        ArrayList<String> inNames = transitionImpl3.prepareSetNameOverridesReordered(sharedElementLastInViews6);
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(str3, ">>>>> Beginning transition <<<<<");
            Log.v(str3, ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it9 = sharedElementFirstOutViews4.iterator();
            while (it9.hasNext()) {
                View view3 = (View) it9.next();
                Log.v(str3, "View: " + view3 + " Name: " + ViewCompat.getTransitionName(view3));
            }
            Log.v(str3, ">>>>> SharedElementLastInViews <<<<<");
            for (Iterator it10 = sharedElementLastInViews6.iterator(); it10.hasNext(); it10 = it10) {
                View view4 = (View) it10.next();
                Log.v(str3, "View: " + view4 + " Name: " + ViewCompat.getTransitionName(view4));
            }
        }
        transitionImpl3.beginDelayedTransition(getContainer(), mergedTransition3);
        transitionImpl3.setNameOverridesReordered(getContainer(), sharedElementFirstOutViews4, sharedElementLastInViews6, inNames, sharedElementNameMapping3);
        FragmentTransition.setViewVisibility(enteringViews, 0);
        transitionImpl3.swapSharedElementTargets(sharedElementTransition, sharedElementFirstOutViews4, sharedElementLastInViews6);
        return startedTransitions4;
    }

    class 6 implements Runnable {
        final /* synthetic */ SpecialEffectsController.Operation val$firstOut;
        final /* synthetic */ boolean val$isPop;
        final /* synthetic */ SpecialEffectsController.Operation val$lastIn;
        final /* synthetic */ ArrayMap val$lastInViews;

        6(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z, ArrayMap arrayMap) {
            this.val$lastIn = operation;
            this.val$firstOut = operation2;
            this.val$isPop = z;
            this.val$lastInViews = arrayMap;
        }

        public void run() {
            FragmentTransition.callSharedElementStartEnd(this.val$lastIn.getFragment(), this.val$firstOut.getFragment(), this.val$isPop, this.val$lastInViews, false);
        }
    }

    class 7 implements Runnable {
        final /* synthetic */ FragmentTransitionImpl val$impl;
        final /* synthetic */ Rect val$lastInEpicenterRect;
        final /* synthetic */ View val$lastInEpicenterView;

        7(FragmentTransitionImpl fragmentTransitionImpl, View view, Rect rect) {
            this.val$impl = fragmentTransitionImpl;
            this.val$lastInEpicenterView = view;
            this.val$lastInEpicenterRect = rect;
        }

        public void run() {
            this.val$impl.getBoundsOnScreen(this.val$lastInEpicenterView, this.val$lastInEpicenterRect);
        }
    }

    class 8 implements Runnable {
        final /* synthetic */ ArrayList val$transitioningViews;

        8(ArrayList arrayList) {
            this.val$transitioningViews = arrayList;
        }

        public void run() {
            FragmentTransition.setViewVisibility(this.val$transitioningViews, 4);
        }
    }

    class 9 implements Runnable {
        final /* synthetic */ SpecialEffectsController.Operation val$operation;
        final /* synthetic */ TransitionInfo val$transitionInfo;

        9(TransitionInfo transitionInfo, SpecialEffectsController.Operation operation) {
            this.val$transitionInfo = transitionInfo;
            this.val$operation = operation;
        }

        public void run() {
            this.val$transitionInfo.completeSpecialEffect();
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Transition for operation " + this.val$operation + "has completed");
            }
        }
    }

    void retainMatchingViews(ArrayMap arrayMap, Collection collection) {
        Iterator<Map.Entry<String, View>> iterator = arrayMap.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, View> entry = (Map.Entry) iterator.next();
            if (!collection.contains(ViewCompat.getTransitionName((View) entry.getValue()))) {
                iterator.remove();
            }
        }
    }

    void captureTransitioningViews(ArrayList arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (ViewGroupCompat.isTransitionGroup(viewGroup)) {
                if (!arrayList.contains(view)) {
                    arrayList.add(viewGroup);
                    return;
                }
                return;
            }
            int count = viewGroup.getChildCount();
            for (int i = 0; i < count; i++) {
                View child = viewGroup.getChildAt(i);
                if (child.getVisibility() == 0) {
                    captureTransitioningViews(arrayList, child);
                }
            }
            return;
        }
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    void findNamedViews(Map map, View view) {
        String transitionName = ViewCompat.getTransitionName(view);
        if (transitionName != null) {
            map.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int count = viewGroup.getChildCount();
            for (int i = 0; i < count; i++) {
                View child = viewGroup.getChildAt(i);
                if (child.getVisibility() == 0) {
                    findNamedViews(map, child);
                }
            }
        }
    }

    void applyContainerChanges(SpecialEffectsController.Operation operation) {
        View view = operation.getFragment().mView;
        operation.getFinalState().applyState(view);
    }

    private static class SpecialEffectsInfo {
        private final SpecialEffectsController.Operation mOperation;
        private final CancellationSignal mSignal;

        SpecialEffectsInfo(SpecialEffectsController.Operation operation, CancellationSignal signal) {
            this.mOperation = operation;
            this.mSignal = signal;
        }

        SpecialEffectsController.Operation getOperation() {
            return this.mOperation;
        }

        CancellationSignal getSignal() {
            return this.mSignal;
        }

        boolean isVisibilityUnchanged() {
            SpecialEffectsController.Operation.State currentState = SpecialEffectsController.Operation.State.from(this.mOperation.getFragment().mView);
            SpecialEffectsController.Operation.State finalState = this.mOperation.getFinalState();
            return currentState == finalState || !(currentState == SpecialEffectsController.Operation.State.VISIBLE || finalState == SpecialEffectsController.Operation.State.VISIBLE);
        }

        void completeSpecialEffect() {
            this.mOperation.completeSpecialEffect(this.mSignal);
        }
    }

    private static class AnimationInfo extends SpecialEffectsInfo {
        private FragmentAnim.AnimationOrAnimator mAnimation;
        private boolean mIsPop;
        private boolean mLoadedAnim;

        AnimationInfo(SpecialEffectsController.Operation operation, CancellationSignal signal, boolean isPop) {
            super(operation, signal);
            this.mLoadedAnim = false;
            this.mIsPop = isPop;
        }

        FragmentAnim.AnimationOrAnimator getAnimation(Context context) {
            if (this.mLoadedAnim) {
                return this.mAnimation;
            }
            this.mAnimation = FragmentAnim.loadAnimation(context, getOperation().getFragment(), getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE, this.mIsPop);
            this.mLoadedAnim = true;
            return this.mAnimation;
        }
    }

    private static class TransitionInfo extends SpecialEffectsInfo {
        private final boolean mOverlapAllowed;
        private final Object mSharedElementTransition;
        private final Object mTransition;

        TransitionInfo(SpecialEffectsController.Operation operation, CancellationSignal signal, boolean isPop, boolean providesSharedElementTransition) {
            Object exitTransition;
            Object enterTransition;
            boolean allowEnterTransitionOverlap;
            super(operation, signal);
            if (operation.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                if (isPop) {
                    enterTransition = operation.getFragment().getReenterTransition();
                } else {
                    enterTransition = operation.getFragment().getEnterTransition();
                }
                this.mTransition = enterTransition;
                if (isPop) {
                    allowEnterTransitionOverlap = operation.getFragment().getAllowReturnTransitionOverlap();
                } else {
                    allowEnterTransitionOverlap = operation.getFragment().getAllowEnterTransitionOverlap();
                }
                this.mOverlapAllowed = allowEnterTransitionOverlap;
            } else {
                if (isPop) {
                    exitTransition = operation.getFragment().getReturnTransition();
                } else {
                    exitTransition = operation.getFragment().getExitTransition();
                }
                this.mTransition = exitTransition;
                this.mOverlapAllowed = true;
            }
            if (providesSharedElementTransition) {
                if (isPop) {
                    this.mSharedElementTransition = operation.getFragment().getSharedElementReturnTransition();
                    return;
                } else {
                    this.mSharedElementTransition = operation.getFragment().getSharedElementEnterTransition();
                    return;
                }
            }
            this.mSharedElementTransition = null;
        }

        Object getTransition() {
            return this.mTransition;
        }

        boolean isOverlapAllowed() {
            return this.mOverlapAllowed;
        }

        public boolean hasSharedElementTransition() {
            return this.mSharedElementTransition != null;
        }

        public Object getSharedElementTransition() {
            return this.mSharedElementTransition;
        }

        FragmentTransitionImpl getHandlingImpl() {
            FragmentTransitionImpl transitionImpl = getHandlingImpl(this.mTransition);
            FragmentTransitionImpl sharedElementTransitionImpl = getHandlingImpl(this.mSharedElementTransition);
            if (transitionImpl == null || sharedElementTransitionImpl == null || transitionImpl == sharedElementTransitionImpl) {
                return transitionImpl != null ? transitionImpl : sharedElementTransitionImpl;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.mTransition + " which uses a different Transition  type than its shared element transition " + this.mSharedElementTransition);
        }

        private FragmentTransitionImpl getHandlingImpl(Object transition) {
            if (transition == null) {
                return null;
            }
            if (FragmentTransition.PLATFORM_IMPL != null && FragmentTransition.PLATFORM_IMPL.canHandle(transition)) {
                return FragmentTransition.PLATFORM_IMPL;
            }
            if (FragmentTransition.SUPPORT_IMPL != null && FragmentTransition.SUPPORT_IMPL.canHandle(transition)) {
                return FragmentTransition.SUPPORT_IMPL;
            }
            throw new IllegalArgumentException("Transition " + transition + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }
    }
}
