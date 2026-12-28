;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.graphics.form

(ns CommandCurrentSelectionForm (:require-macros [JR]))

(JR/register 'CommandCurrentSelectionForm 'ScrollCurrentSelectionForm '[UpdateMyFontInterface])

(def jsv_BUTTON_GAP (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_BUTTON_GAP [] (JR/ensure-init jclinit-state jclinit) @jsv_BUTTON_GAP)
(defn jstatic_set_BUTTON_GAP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BUTTON_GAP v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_BUTTON_GAP 3)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :selectedAnimationArray nil)
  (JR/fdefault this :unSelectedAnimationArray nil)
    (JR/fset this :selectedAnimationArray (JR/anew "Object" 1 16))
    (JR/fset this :unSelectedAnimationArray (JR/anew "Object" 1 16))
  this)

    
(defn jm_centeredLeft_1 [this p_width]
  (let [ l_width p_width]
        (JR/idiv (int (JR/unchecked-subtract (JR/invoke (JR/fget this :rectangle) :jm_getMaxX_0) l_width)) 2)))
(JR/signature 'CommandCurrentSelectionForm :jm_centeredLeft_1 "I" 'jm_centeredLeft_1)

    
(defn jm_getXVerticalForm_4 [this p_index p_item p_dx p_dy]
  (let [ l_index p_index l_item p_item l_dx p_dx l_dy p_dy l_buttonWidth (volatile! nil)]
        (vreset! l_buttonWidth (- (JR/add (JR/invoke l_item :jm_getMinimumWidth_0) (JR/fget this :border)) (CommandCurrentSelectionForm/jstatic_BUTTON_GAP)))
        (JR/add (JR/add (int (JR/unchecked-subtract (CommandCurrentSelectionForm/jm_centeredLeft_1 this @l_buttonWidth) l_dx)) (JR/fget this :halfBorder)) (CommandCurrentSelectionForm/jstatic_BUTTON_GAP))))
(JR/signature 'CommandCurrentSelectionForm :jm_getXVerticalForm_4 "ILorg/allbinary/graphics/form/item/ABCustomItem;II" 'jm_getXVerticalForm_4)

    
(defn jm_getSelectedIndexForPointVerticalDx_4 [this p_index p_item p_dx p_dy]
  (let [ l_index p_index l_item p_item l_dx p_dx l_dy p_dy]
        (CommandCurrentSelectionForm/jm_centeredLeft_1 this (JR/add (JR/invoke l_item :jm_getMinimumWidth_0) (JR/fget this :border)))))
(JR/signature 'CommandCurrentSelectionForm :jm_getSelectedIndexForPointVerticalDx_4 "ILorg/allbinary/graphics/form/item/ABCustomItem;II" 'jm_getSelectedIndexForPointVerticalDx_4)

    
(defn jinit_6 [this p_title p_items p_border p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor]
  (let [ l_title p_title l_items p_items l_border p_border l_moveForSmallScreen p_moveForSmallScreen l_backgroundBasicColor p_backgroundBasicColor l_foregroundBasicColor p_foregroundBasicColor]
        (ScrollCurrentSelectionForm/jinit_8 this l_title l_items (JR/scall 'ItemPaintableFactory :jm_getInstance_0) l_border (int (JR/unchecked-negate (JR/c2i 3))) l_moveForSmallScreen l_backgroundBasicColor l_foregroundBasicColor) (jinitfields this)
        (CommandCurrentSelectionForm/jm_initAnimations_0 this)
        (CommandCurrentSelectionForm/jm_addAll_1 this l_items))
  this)

(defn jnew_6 [p_title p_items p_border p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'CommandCurrentSelectionForm)] (jinit_6 o p_title p_items p_border p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics p_graphics]
        (CommandCurrentSelectionForm/jm_updateAll_2 this l_graphics (JR/invoke this :jm_getAllitems_0))
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_updateMeasurement_1 l_graphics)))
(JR/signature 'CommandCurrentSelectionForm :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_initAnimations_0 [this]
  (let [ l_nullAnimation (volatile! nil) l_index (volatile! nil)]
        (vreset! l_nullAnimation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
        (do (vreset! l_index (JR/alen (JR/fget this :selectedAnimationArray)))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (JR/aset* (JR/fget this :selectedAnimationArray) @l_index @l_nullAnimation)))
        (do (vreset! l_index (JR/alen (JR/fget this :unSelectedAnimationArray)))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (JR/aset* (JR/fget this :unSelectedAnimationArray) @l_index @l_nullAnimation)))))

    
(defn jm_addAll_1 [this p_items]
  (let [ l_items p_items l_index (volatile! nil)]
        (do (vreset! l_index (JR/alen l_items))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (CommandCurrentSelectionForm/jm_addAt_2 this @l_index (JR/aget* l_items @l_index))))))
(JR/signature 'CommandCurrentSelectionForm :jm_addAll_1 "[Lorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_addAll_1)

    
(defn jm_addAt_2 [this p_index p_item]
  (let [ l_index p_index l_item p_item l_basicColorFactory (volatile! nil) l_buttonColor (volatile! nil) l_selectedButtonColor (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_adjustedBorder (volatile! nil) l_offset (volatile! nil) l_rectWidth (volatile! nil) l_rectHeight (volatile! nil)]
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (vreset! l_buttonColor (JR/fget @l_basicColorFactory :TRANSPARENT_GREY))
        (vreset! l_selectedButtonColor (JR/fget @l_basicColorFactory :TRANSPARENT_RED))
        (vreset! l_width (JR/invoke l_item :jm_getMinimumWidth_0))
        (vreset! l_height (JR/invoke l_item :jm_getMinimumHeight_0))
        (vreset! l_adjustedBorder (CommandCurrentSelectionForm/jstatic_BUTTON_GAP))
        (vreset! l_offset (- (JR/add (JR/fget this :halfBorder) @l_adjustedBorder)))
        (vreset! l_rectWidth (- (JR/add @l_width (JR/fget this :border)) @l_adjustedBorder))
        (vreset! l_rectHeight (- (JR/add @l_height (JR/fget this :border)) @l_adjustedBorder))
        (if (or (JR/scall 'J2MEUtil :jm_isJ2ME_0) (JR/scall 'J2MEUtil :jm_isHTML_0))
            (do
            (JR/aset* (JR/fget this :selectedAnimationArray) l_index (RectangleAdjustedAnimation/jnew_5 @l_rectWidth @l_rectHeight @l_offset @l_offset @l_selectedButtonColor)))
            (do
            (JR/aset* (JR/fget this :selectedAnimationArray) l_index (RectangleFilledAdjustedAnimation/jnew_5 @l_rectWidth @l_rectHeight @l_offset @l_offset @l_selectedButtonColor))))
        (vreset! l_adjustedBorder 4)
        (if (or (JR/scall 'J2MEUtil :jm_isJ2ME_0) (JR/scall 'J2MEUtil :jm_isHTML_0))
            (do
            (JR/aset* (JR/fget this :unSelectedAnimationArray) l_index (RectangleAdjustedAnimation/jnew_5 @l_rectWidth @l_rectHeight @l_offset @l_offset @l_buttonColor)))
            (do
            (JR/aset* (JR/fget this :unSelectedAnimationArray) l_index (RectangleFilledAdjustedAnimation/jnew_5 @l_rectWidth @l_rectHeight @l_offset @l_offset @l_buttonColor))))))
(JR/signature 'CommandCurrentSelectionForm :jm_addAt_2 "ILorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_addAt_2)

    
(defn jm_updateAll_2 [this p_graphics p_items]
  (let [ l_graphics p_graphics l_items p_items l_index (volatile! nil)]
        (do (vreset! l_index (JR/alen l_items))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (JR/invoke (JR/aget* l_items @l_index) :jm_preMeasurement_1 l_graphics)
            (CommandCurrentSelectionForm/jm_updateAt_2 this @l_index (JR/aget* l_items @l_index))))))
(JR/signature 'CommandCurrentSelectionForm :jm_updateAll_2 "Ljavax/microedition/lcdui/Graphics;[Lorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_updateAll_2)

    
(defn jm_updateAt_2 [this p_index p_item]
  (let [ l_index p_index l_item p_item l_basicColorFactory (volatile! nil) l_buttonColor (volatile! nil) l_selectedButtonColor (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_adjustedBorder (volatile! nil) l_offset (volatile! nil) l_rectWidth (volatile! nil) l_rectHeight (volatile! nil) l_rectangleAdjustedAnimation (volatile! nil)]
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (vreset! l_buttonColor (JR/fget @l_basicColorFactory :TRANSPARENT_GREY))
        (vreset! l_selectedButtonColor (JR/fget @l_basicColorFactory :TRANSPARENT_RED))
        (vreset! l_width (JR/invoke l_item :jm_getMinimumWidth_0))
        (vreset! l_height (JR/invoke l_item :jm_getMinimumHeight_0))
        (vreset! l_adjustedBorder (CommandCurrentSelectionForm/jstatic_BUTTON_GAP))
        (vreset! l_offset (- (JR/add (JR/fget this :halfBorder) @l_adjustedBorder)))
        (vreset! l_rectWidth (- (JR/add @l_width (JR/fget this :border)) @l_adjustedBorder))
        (vreset! l_rectHeight (- (JR/add @l_height (JR/fget this :border)) @l_adjustedBorder))
        (if (or (JR/scall 'J2MEUtil :jm_isJ2ME_0) (JR/scall 'J2MEUtil :jm_isHTML_0))
            (do
            (vreset! l_rectangleAdjustedAnimation (JR/aget* (JR/fget this :selectedAnimationArray) l_index))
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setWidth_1 @l_rectWidth)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setHeight_1 @l_rectHeight)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setOffsetX_1 @l_offset)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setOffsetY_1 @l_offset)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setBasicColorP_1 @l_selectedButtonColor))
            (do
            (vreset! l_rectangleAdjustedAnimation (JR/aget* (JR/fget this :selectedAnimationArray) l_index))
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setWidth_1 @l_rectWidth)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setHeight_1 @l_rectHeight)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setOffsetX_1 @l_offset)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setOffsetY_1 @l_offset)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setBasicColorP_1 @l_selectedButtonColor)))
        (vreset! l_adjustedBorder 4)
        (if (or (JR/scall 'J2MEUtil :jm_isJ2ME_0) (JR/scall 'J2MEUtil :jm_isHTML_0))
            (do
            (vreset! l_rectangleAdjustedAnimation (JR/aget* (JR/fget this :unSelectedAnimationArray) l_index))
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setWidth_1 @l_rectWidth)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setHeight_1 @l_rectHeight)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setOffsetX_1 @l_offset)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setOffsetY_1 @l_offset)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setBasicColorP_1 @l_buttonColor))
            (do
            (vreset! l_rectangleAdjustedAnimation (JR/aget* (JR/fget this :unSelectedAnimationArray) l_index))
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setWidth_1 @l_rectWidth)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setHeight_1 @l_rectHeight)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setOffsetX_1 @l_offset)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setOffsetY_1 @l_offset)
            (JR/invoke @l_rectangleAdjustedAnimation :jm_setBasicColorP_1 @l_buttonColor)))))
(JR/signature 'CommandCurrentSelectionForm :jm_updateAt_2 "ILorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_updateAt_2)

    
(defn jm_getSelectedCommand_0 [this]
  (let [ l_index (volatile! nil) l_commandTextItem (volatile! nil)]
        (vreset! l_index (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_getSelectedIndex_0))
        (vreset! l_commandTextItem (JR/invoke this :jm_get_1 @l_index))
        (JR/invoke @l_commandTextItem :jm_getCommand_0)))

    
(defn jm_append_1 [this p_item]
  (let [ l_item p_item l_result (volatile! nil)]
        (vreset! l_result (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_append_1 l_item))
        (CommandCurrentSelectionForm/jm_addAt_2 this @l_result l_item)
        @l_result))
(JR/signature 'CommandCurrentSelectionForm :jm_append_1 "Lorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_append_1)

    
(defn jm_delete_1 [this p_itemNum]
  (let [ l_itemNum p_itemNum]
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_delete_1 l_itemNum)))
(JR/signature 'CommandCurrentSelectionForm :jm_delete_1 "I" 'jm_delete_1)

    
(defn jm_deleteAll_0 [this]
  (let []
        (CommandCurrentSelectionForm/jm_initAnimations_0 this)
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_deleteAll_0)))

    
(defn jm_insert_2 [this p_itemNum p_item]
  (let [ l_itemNum p_itemNum l_item p_item]
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_insert_2 l_itemNum l_item)))
(JR/signature 'CommandCurrentSelectionForm :jm_insert_2 "ILorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_insert_2)

    
(defn jm_set_2 [this p_itemNum p_item]
  (let [ l_itemNum p_itemNum l_item p_item]
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_set_2 l_itemNum l_item)))
(JR/signature 'CommandCurrentSelectionForm :jm_set_2 "ILorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_set_2)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics p_graphics]
        (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 l_graphics)
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_paint_1 l_graphics)))
(JR/signature 'CommandCurrentSelectionForm :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_paintItem_5 [this p_graphics p_index p_item p_x p_y]
  (let [ l_graphics p_graphics l_index p_index l_item p_item l_x p_x l_y p_y]
        (JR/invoke (JR/aget* (JR/fget this :selectedAnimationArray) l_index) :jm_paintXY_3 l_graphics l_x l_y)
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_paintItem_5 l_graphics l_index l_item l_x l_y)))
(JR/signature 'CommandCurrentSelectionForm :jm_paintItem_5 "Ljavax/microedition/lcdui/Graphics;ILorg/allbinary/graphics/form/item/ABCustomItem;II" 'jm_paintItem_5)

    
(defn jm_paintUnselectedItem_5 [this p_graphics p_index p_item p_x p_y]
  (let [ l_graphics p_graphics l_index p_index l_item p_item l_x p_x l_y p_y]
        (JR/invoke (JR/aget* (JR/fget this :unSelectedAnimationArray) l_index) :jm_paintXY_3 l_graphics l_x l_y)
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_paintUnselectedItem_5 l_graphics l_index l_item l_x l_y)))
(JR/signature 'CommandCurrentSelectionForm :jm_paintUnselectedItem_5 "Ljavax/microedition/lcdui/Graphics;ILorg/allbinary/graphics/form/item/ABCustomItem;II" 'jm_paintUnselectedItem_5)



