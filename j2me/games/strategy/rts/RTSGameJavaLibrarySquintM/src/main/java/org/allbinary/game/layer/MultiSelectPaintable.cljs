;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.layer

(ns MultiSelectPaintable (:require-macros [JR]))

(JR/register 'MultiSelectPaintable 'SelectionHudPaintable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rootNameList nil)
  (JR/fdefault this :totalCharArray nil)
  (JR/fdefault this :rootNamesString nil)
  (JR/fdefault this :TOTAL nil)
  (JR/fdefault this :backgroundColor 0)
  (JR/fdefault this :totalWidth 0)
  (JR/fdefault this :textLine2Y 0)
    (JR/fset this :rootNameList (BasicArrayListD/jnew_0))
    (JR/fset this :totalCharArray (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_CHAR_ARRAY))
    (JR/fset this :rootNamesString (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :TOTAL "Total Selected: ")
    (JR/fset this :backgroundColor (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :GREY) :jm_intValue_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (SelectionHudPaintable/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MultiSelectPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_updateMeasurement_1 @l_graphics)
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :totalWidth (JR/invoke @l_font :jm_stringWidth_1 (JR/fget this :TOTAL)))
        (JR/fset this :textLine2Y (JR/add (JR/fget this :y) (JR/invoke @l_font :jm_getHeight_0)))))
(JR/signature 'MultiSelectPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_update_1 [this p_list]
  (let [ l_list (volatile! p_list) l_size (volatile! nil) l_rtsLayer (volatile! nil) l_index (volatile! nil) l_COMMA_SEP (volatile! nil) l_stringBuffer (volatile! nil) l_rootName (volatile! nil)]
        (JR/invoke this :jm_clear_0)
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (JR/fset this :totalCharArray (JR/invoke (JR/invoke this :jm_getPrimitiveLongUtil_0) :jm_getCharArray_1 @l_size))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_rtsLayer (JR/invoke @l_list :jm_get_1 @l_index))
            (if (not (JR/invoke (JR/fget this :rootNameList) :jm_contains_1 (JR/invoke @l_rtsLayer :jm_getRootName_0)))
                (do
                (JR/invoke (JR/fget this :rootNameList) :jm_add_1 (JR/invoke @l_rtsLayer :jm_getRootName_0))))))
        (vreset! l_COMMA_SEP (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/fget this :rootNameList) :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_rootName (JR/invoke (JR/fget this :rootNameList) :jm_get_1 @l_index))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_rootName)
            (if (not (== @l_index 0))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 @l_COMMA_SEP)))))
        (JR/fset this :rootNamesString (JR/to-string-of @l_stringBuffer))))
(JR/signature 'MultiSelectPaintable :jm_update_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_update_1)

    
(defn jm_clear_0 [this]
  (let []
        (JR/invoke (JR/fget this :rootNameList) :jm_clear_0)))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke @l_graphics :jm_setColor_1 (JR/fget this :backgroundColor))
        (JR/invoke @l_graphics :jm_drawRect_4 (JR/invoke this :jm_getX_0) (JR/fget this :y) (JR/invoke this :jm_getWidth_0) (JR/invoke this :jm_getHeight_0))
        (JR/invoke @l_graphics :jm_setColor_1 (JR/invoke this :jm_getColor_0))
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :TOTAL) (JR/fget this :textX) (JR/fget this :y) 0)
        (JR/invoke @l_graphics :jm_drawChars_6 (JR/fget this :totalCharArray) 0 (JR/invoke (JR/invoke this :jm_getPrimitiveLongUtil_0) :jm_getCurrentTotalDigits_0) (JR/add (JR/fget this :textX) (JR/fget this :totalWidth)) (JR/fget this :y) 0)
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :rootNamesString) (JR/fget this :textX) (JR/fget this :textLine2Y) 0)))
(JR/signature 'MultiSelectPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



