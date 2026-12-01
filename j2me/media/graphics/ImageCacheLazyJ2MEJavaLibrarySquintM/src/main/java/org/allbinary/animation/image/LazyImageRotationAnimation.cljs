;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.animation.image

(ns LazyImageRotationAnimation (:require-macros [JR]))

(JR/register 'LazyImageRotationAnimation 'RotationAnimation '[])

(def jsv_SET_REAL_ANIMATION (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SET_REAL_ANIMATION [] (JR/ensure-init jclinit-state jclinit) @jsv_SET_REAL_ANIMATION)
(defn jstatic_set_SET_REAL_ANIMATION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SET_REAL_ANIMATION v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SET_REAL_ANIMATION "setRealAnimation")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :layoutIndex 0)
  (JR/fdefault this :instanceId 0)
  (JR/fdefault this :animationInterfaceFactoryInterface nil)
  (JR/fdefault this :NULL_INDEX_ANIMATION nil)
  (JR/fdefault this :animation nil)
  (JR/fdefault this :scaleProperties nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :scaleProperties (JR/sget 'ScaleProperties "instance"))
  this)

    
(defn jinit_5 [this p_layoutIndex p_instanceId p_scaleProperties p_animationInterfaceFactoryInterface p_animationBehavior]
  (let [ l_layoutIndex (volatile! p_layoutIndex) l_instanceId (volatile! p_instanceId) l_scaleProperties (volatile! p_scaleProperties) l_animationInterfaceFactoryInterface (volatile! p_animationInterfaceFactoryInterface) l_animationBehavior (volatile! p_animationBehavior) l_imageCache (volatile! nil)]
        (RotationAnimation/jinit_3 this (JR/scall 'AngleInfo :jm_getInstance_1 (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :QUARTER_TOTAL_ANGLE)) (JR/scall 'CircularIndexUtil :jm_createInstance_1 4) @l_animationBehavior) (jinitfields this)
        (JR/fset this :layoutIndex @l_layoutIndex)
        (JR/fset this :instanceId @l_instanceId)
        (JR/fset this :animationInterfaceFactoryInterface @l_animationInterfaceFactoryInterface)
        (vreset! l_imageCache (JR/scall 'ImageCacheFactory :jm_getInstance_0))
        (JR/invoke @l_imageCache :jm_add_1 this)
        (JR/fset this :scaleProperties @l_scaleProperties)
        (JR/fset this :NULL_INDEX_ANIMATION (JR/invoke (JR/scall 'NullRotationAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
        nil
        (JR/fset this :animation (let [jlocal (LazyImageRotationAnimation_ActualRotationAnimation/jnew_1 this)] (JR/fset jlocal :jcap_animationBehavior @l_animationBehavior) jlocal)))
  this)

(defn jnew_5 [p_layoutIndex p_instanceId p_scaleProperties p_animationInterfaceFactoryInterface p_animationBehavior ]
  (let [o (JR/alloc 'LazyImageRotationAnimation)] (jinit_5 o p_layoutIndex p_instanceId p_scaleProperties p_animationInterfaceFactoryInterface p_animationBehavior) o))

    
(defn jm_setRealAnimation_0 [this]
  (let [ l_animation (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_animation (JR/fget this :animation))
            (JR/invoke (JR/fget this :animationInterfaceFactoryInterface) :jm_setInitialScale_1 (JR/fget this :scaleProperties))
            (JR/fset this :animation (JR/invoke (JR/fget this :animationInterfaceFactoryInterface) :jm_getInstance_1 (JR/fget this :instanceId)))
            (JR/invoke (JR/fget this :animation) :jm_setState_1 @l_animation))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (LazyImageRotationAnimation/jstatic_SET_REAL_ANIMATION) @l_e)) :else (throw jt)))))))

    
(defn jm_setScale_2 [this p_scaleX p_scaleY]
  (let [ l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY)]
        (JR/invoke (JR/fget this :animation) :jm_setScale_2 @l_scaleX @l_scaleY)))
(JR/signature 'LazyImageRotationAnimation :jm_setScale_2 "FF" 'jm_setScale_2)

    
(defn jm_getAnimationBehavior_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getAnimationBehavior_0)))

    
(defn jm_set_1 [this p_gl]
  (let [ l_gl (volatile! p_gl)]
        (JR/invoke (JR/fget this :animation) :jm_set_1 @l_gl)))
(JR/signature 'LazyImageRotationAnimation :jm_set_1 "Ljavax/microedition/khronos/opengles/GL;" 'jm_set_1)

    
(defn jm_setAlpha_1 [this p_alpha]
  (let [ l_alpha (volatile! p_alpha)]
        (JR/invoke (JR/fget this :animation) :jm_setAlpha_1 @l_alpha)))
(JR/signature 'LazyImageRotationAnimation :jm_setAlpha_1 "I" 'jm_setAlpha_1)

    
(defn jm_setDx_1 [this p_dx]
  (let [ l_dx (volatile! p_dx)]
        (JR/invoke (JR/fget this :animation) :jm_setDx_1 @l_dx)))
(JR/signature 'LazyImageRotationAnimation :jm_setDx_1 "I" 'jm_setDx_1)

    
(defn jm_setDy_1 [this p_dy]
  (let [ l_dy (volatile! p_dy)]
        (JR/invoke (JR/fget this :animation) :jm_setDy_1 @l_dy)))
(JR/signature 'LazyImageRotationAnimation :jm_setDy_1 "I" 'jm_setDy_1)

    
(defn jm_setMaxScale_2 [this p_maxScaleX p_maxScaleY]
  (let [ l_maxScaleX (volatile! p_maxScaleX) l_maxScaleY (volatile! p_maxScaleY)]
        (JR/invoke (JR/fget this :animation) :jm_setMaxScale_2 @l_maxScaleX @l_maxScaleY)))
(JR/signature 'LazyImageRotationAnimation :jm_setMaxScale_2 "FF" 'jm_setMaxScale_2)

    
(defn jm_nextRotation_0 [this]
  (let [ l_rotationAnimation (volatile! nil)]
        (vreset! l_rotationAnimation (JR/fget this :animation))
        (JR/invoke @l_rotationAnimation :jm_nextRotation_0)))

    
(defn jm_previousRotation_0 [this]
  (let [ l_rotationAnimation (volatile! nil)]
        (vreset! l_rotationAnimation (JR/fget this :animation))
        (JR/invoke @l_rotationAnimation :jm_previousRotation_0)))

    
(defn jm_nextRotationX_0 [this]
  (let [ l_rotationAnimation (volatile! nil)]
        (vreset! l_rotationAnimation (JR/fget this :animation))
        (JR/invoke @l_rotationAnimation :jm_nextRotationX_0)))

    
(defn jm_previousRotationX_0 [this]
  (let [ l_rotationAnimation (volatile! nil)]
        (vreset! l_rotationAnimation (JR/fget this :animation))
        (JR/invoke @l_rotationAnimation :jm_previousRotationX_0)))

    
(defn jm_nextRotationZ_0 [this]
  (let [ l_rotationAnimation (volatile! nil)]
        (vreset! l_rotationAnimation (JR/fget this :animation))
        (JR/invoke @l_rotationAnimation :jm_nextRotationZ_0)))

    
(defn jm_previousRotationZ_0 [this]
  (let [ l_rotationAnimation (volatile! nil)]
        (vreset! l_rotationAnimation (JR/fget this :animation))
        (JR/invoke @l_rotationAnimation :jm_previousRotationZ_0)))

    
(defn jm_changeBasicColor_1 [this p_basicColor]
  (let [ l_basicColor (volatile! p_basicColor)]
        (JR/invoke (JR/fget this :animation) :jm_changeBasicColor_1 @l_basicColor)))
(JR/signature 'LazyImageRotationAnimation :jm_changeBasicColor_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_changeBasicColor_1)

    
(defn jm_getBasicColorP_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getBasicColorP_0)))

    
(defn jm_getChangeBasicColor_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getChangeBasicColor_0)))

    
(defn jm_getChangeColor_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getChangeColor_0)))

    
(defn jm_getColor_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getColor_0)))

    
(defn jm_getDx_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getDx_0)))

    
(defn jm_getDy_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getDy_0)))

    
(defn jm_isThreed_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_isThreed_0)))

    
(defn jm_nextFrame_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_nextFrame_0)))

    
(defn jm_reset_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_reset_0)))

    
(defn jm_setFrame_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :animation) :jm_setFrame_1 @l_index)))
(JR/signature 'LazyImageRotationAnimation :jm_setFrame_1 "I" 'jm_setFrame_1)

    
(defn jm_getFrame_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getFrame_0)))

    
(defn jm_getAnimationSize_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getAnimationSize_0)))

    
(defn jm_getSize_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getSize_0)))

    
(defn jm_previousFrame_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_previousFrame_0)))

    
(defn jm_isLastFrame_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_isLastFrame_0)))

    
(defn jm_setSequence_1 [this p_sequence]
  (let [ l_sequence (volatile! p_sequence)]
        (JR/invoke (JR/fget this :animation) :jm_setSequence_1 @l_sequence)))
(JR/signature 'LazyImageRotationAnimation :jm_setSequence_1 "[I" 'jm_setSequence_1)

    
(defn jm_getSequence_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getSequence_0)))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/invoke (JR/fget this :animation) :jm_getWidth_0)))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :animation) :jm_paintXY_3 @l_graphics @l_x @l_y))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'LazyImageRotationAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)

    
(defn jm_paintThreedXYZ_4 [this p_graphics p_x p_y p_z]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :animation) :jm_paintThreedXYZ_4 @l_graphics @l_x @l_y @l_z))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'LazyImageRotationAnimation :jm_paintThreedXYZ_4 "Ljavax/microedition/lcdui/Graphics;III" 'jm_paintThreedXYZ_4)

    
(defn jm_toString_0 [this]
  (let [ l_commonSeps (volatile! nil) l_image (volatile! nil)]
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_image (JR/invoke (JR/fget this :animationInterfaceFactoryInterface) :jm_getImage_0))
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke-super 'RotationAnimation this :jm_toString_0)) :jm_append_1 (JR/fget @l_commonSeps :SPACE)) :jm_append_1 (JR/invoke @l_image :jm_getName_0)) :jm_append_1 (JR/fget @l_commonSeps :SPACE)) :jm_appendint_1 (JR/i32 (JR/invoke @l_image :jm_getWidth_0))) :jm_append_1 (JR/fget @l_commonSeps :SPACE)) :jm_appendint_1 (JR/invoke @l_image :jm_getHeight_0)))))



(ns LazyImageRotationAnimation_ActualRotationAnimation (:require-macros [JR]))

(JR/register 'LazyImageRotationAnimation_ActualRotationAnimation 'RotationAnimation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lazyImageRotationAnimation nil)
  (JR/fdefault this :index 0)
  this)

            
(defn jinit_1 [this p_lazyImageRotationAnimation]
  (let [ l_lazyImageRotationAnimation (volatile! p_lazyImageRotationAnimation)]
                (RotationAnimation/jinit_3 this (JR/scall 'AngleInfo :jm_getInstance_1 (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :QUARTER_TOTAL_ANGLE)) (JR/scall 'CircularIndexUtil :jm_createInstance_1 4) (JR/fget this :jcap_animationBehavior)) (jinitfields this)
                (JR/fset this :lazyImageRotationAnimation @l_lazyImageRotationAnimation))
  this)

(defn jnew_1 [p_lazyImageRotationAnimation ]
  (let [o (JR/alloc 'LazyImageRotationAnimation_ActualRotationAnimation)] (jinit_1 o p_lazyImageRotationAnimation) o))

            
(defn jm_setFrame_1 [this p_index]
  (let [ l_index (volatile! p_index)]
                (JR/fset this :index @l_index)))
(JR/signature 'LazyImageRotationAnimation_ActualRotationAnimation :jm_setFrame_1 "I" 'jm_setFrame_1)

            
(defn jm_getFrame_0 [this]
  (let []
                (JR/fget this :index)))

            
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_logUtil (volatile! nil) l_e (volatile! nil)]
                (try (do
                    (JR/invoke (JR/scall 'ImageCacheFactory :jm_getInstance_0) :jm_insertFirst_1 (JR/enclosing this 'LazyImageRotationAnimation))
                    (JR/fset (JR/fget this :lazyImageRotationAnimation) :animation (JR/fget (JR/fget this :lazyImageRotationAnimation) :NULL_INDEX_ANIMATION)))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'LazyImageRotationAnimation_ActualRotationAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)

            
(defn jm_paintThreedXYZ_4 [this p_graphics p_x p_y p_z]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z) l_logUtil (volatile! nil) l_e (volatile! nil)]
                (try (do
                    (JR/invoke (JR/scall 'ImageCacheFactory :jm_getInstance_0) :jm_insertFirst_1 (JR/enclosing this 'LazyImageRotationAnimation))
                    (JR/fset (JR/fget this :lazyImageRotationAnimation) :animation (JR/fget (JR/fget this :lazyImageRotationAnimation) :NULL_INDEX_ANIMATION)))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'LazyImageRotationAnimation_ActualRotationAnimation :jm_paintThreedXYZ_4 "Ljavax/microedition/lcdui/Graphics;III" 'jm_paintThreedXYZ_4)



