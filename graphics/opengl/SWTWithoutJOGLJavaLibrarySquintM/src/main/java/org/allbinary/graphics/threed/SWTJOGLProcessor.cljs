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
;; package org.allbinary.graphics.threed

;;SWTWithoutJOGL
(ns SWTJOGLProcessor (:require-macros [JR]))

(JR/register 'SWTJOGLProcessor nil '[java.lang.Runnable])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SWTJOGLProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :glHolder nil)
    (JR/fset this :glHolder (let [] (JR/anon 'GLHolder this {
        :jm_run_1 (fn [jthis p_renderer] (let [ l_renderer (volatile! p_renderer)]
            nil))} [])))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SWTJOGLProcessor)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SWTJOGLProcessor/jstatic_instance)))

    
(defn jm_init_2 [this p_display p_comp]
  (let [ l_display (volatile! p_display) l_comp (volatile! p_comp)]
        nil))
(JR/signature 'SWTJOGLProcessor :jm_init_2 "Ljava/lang/Object;Ljava/lang/Object;" 'jm_init_2)

    
(defn jm_isHolderCreated_0 [this]
  (let []
        (JR/fget (JR/fget this :glHolder) :isCreated)))

    
(defn jm_setRenderer_1 [this p_renderer]
  (let [ l_renderer (volatile! p_renderer)]
        nil))
(JR/signature 'SWTJOGLProcessor :jm_setRenderer_1 "Ljava/lang/Object;" 'jm_setRenderer_1)

    
(defn jm_isJOGL_0 [this]
  (let []
        false))

    
(defn jm_createSurface_0 [this]
  (let []
        nil))

    
(defn jm_onSurfaceCreated_0 [this]
  (let []
        nil))

    
(defn jm_onSurfaceChangedForEvent_1 [this p_event]
  (let [ l_event (volatile! p_event)]
        nil))
(JR/signature 'SWTJOGLProcessor :jm_onSurfaceChangedForEvent_1 "Ljava/lang/Object;" 'jm_onSurfaceChangedForEvent_1)

    
(defn jm_onSurfaceChanged_0 [this]
  (let []
        nil))

    
(defn jm_onSurfaceChangedWH_2 [this p_width p_height]
  (let [ l_width (volatile! p_width) l_height (volatile! p_height)]
        nil))
(JR/signature 'SWTJOGLProcessor :jm_onSurfaceChangedWH_2 "II" 'jm_onSurfaceChangedWH_2)

    
(defn jm_addListener_0 [this]
  (let []
        nil))

    
(defn jm_addListeners_1 [this p_midlet]
  (let [ l_midlet (volatile! p_midlet)]
        nil))
(JR/signature 'SWTJOGLProcessor :jm_addListeners_1 "Ljavax/microedition/midlet/MIDlet;" 'jm_addListeners_1)

    
(defn jm_run_0 [this]
  (let []
        nil))

    
(defn jm_clear_0 [this]
  (let []
        nil))

    
(defn jm_setCustom_3 [this p_width p_height p_ratio]
  (let [ l_width (volatile! p_width) l_height (volatile! p_height) l_ratio (volatile! p_ratio)]
        nil))
(JR/signature 'SWTJOGLProcessor :jm_setCustom_3 "IIF" 'jm_setCustom_3)

    
(defn jm_setRatioProcessor_1 [this p_ratioProcessor]
  (let [ l_ratioProcessor (volatile! p_ratioProcessor)]
        nil))
(JR/signature 'SWTJOGLProcessor :jm_setRatioProcessor_1 "Lorg/allbinary/graphics/threed/RatioProcessor;" 'jm_setRatioProcessor_1)

    
(defn jm_charWidth_2 [this p_font p_ch]
  (let [ l_font (volatile! p_font) l_ch (volatile! p_ch)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'SWTJOGLProcessor :jm_charWidth_2 "Ljavax/microedition/lcdui/Font;C" 'jm_charWidth_2)

    
(defn jm_charsWidth_4 [this p_font p_ch p_offset p_length]
  (let [ l_font (volatile! p_font) l_ch (volatile! p_ch) l_offset (volatile! p_offset) l_length (volatile! p_length)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'SWTJOGLProcessor :jm_charsWidth_4 "Ljavax/microedition/lcdui/Font;[CII" 'jm_charsWidth_4)

    
(defn jm_stringWidth_2 [this p_font p_str]
  (let [ l_font (volatile! p_font) l_str (volatile! p_str)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'SWTJOGLProcessor :jm_stringWidth_2 "Ljavax/microedition/lcdui/Font;Ljava/lang/String;" 'jm_stringWidth_2)

    
(defn jm_substringWidth_4 [this p_font p_str p_offset p_len]
  (let [ l_font (volatile! p_font) l_str (volatile! p_str) l_offset (volatile! p_offset) l_len (volatile! p_len)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'SWTJOGLProcessor :jm_substringWidth_4 "Ljavax/microedition/lcdui/Font;Ljava/lang/String;II" 'jm_substringWidth_4)



