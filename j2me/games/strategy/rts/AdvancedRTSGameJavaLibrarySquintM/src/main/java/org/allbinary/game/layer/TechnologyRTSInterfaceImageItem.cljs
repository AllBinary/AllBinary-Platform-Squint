;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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

(ns TechnologyRTSInterfaceImageItem (:require-macros [JR]))

(JR/register 'TechnologyRTSInterfaceImageItem 'ABCustomImageItem '[UpdateMyFontInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rtsInterface nil)
  (JR/fdefault this :primitiveLongUtil nil)
  (JR/fdefault this :LEVEL nil)
  (JR/fdefault this :COST nil)
  (JR/fdefault this :DOLLAR nil)
  (JR/fdefault this :myFontProcessor nil)
  (JR/fdefault this :costString nil)
  (JR/fdefault this :costLength 0)
  (JR/fdefault this :levelString nil)
  (JR/fdefault this :levelLength 0)
  (JR/fdefault this :adjustedCostLabelY 0)
  (JR/fdefault this :adjustedCostX 0)
  (JR/fdefault this :adjustedCostY 0)
  (JR/fdefault this :adjustedLevelX 0)
  (JR/fdefault this :adjustedLevelY 0)
    (JR/fset this :primitiveLongUtil (JR/scall 'PrimitiveLongUtil :jm_createPowerOfTen_1 10000))
    (JR/fset this :LEVEL "Level")
    (JR/fset this :COST "Cost")
    (JR/fset this :DOLLAR "$")
    (JR/fset this :myFontProcessor (UpdateMyFontProcessor/jnew_1 this))
    (JR/fset this :costString (JR/invoke (JR/scall 'CharArrayFactory :jm_getInstance_0) :jm_getZeroCharArray_0))
    (JR/fset this :levelString (JR/invoke (JR/scall 'CharArrayFactory :jm_getInstance_0) :jm_getZeroCharArray_0))
  this)

    
(defn jinit_6 [this p_label p_img p_layout p_altText p_basicColor p_rtsInterface]
  (let [ l_label (volatile! p_label) l_img (volatile! p_img) l_layout (volatile! p_layout) l_altText (volatile! p_altText) l_basicColor (volatile! p_basicColor) l_rtsInterface (volatile! p_rtsInterface)]
        (ABCustomImageItem/jinit_6 this @l_label @l_img @l_layout @l_altText @l_basicColor 0) (jinitfields this)
        (JR/fset this :rtsInterface @l_rtsInterface)
        (JR/invoke this :jm_update_0))
  this)

(defn jnew_6 [p_label p_img p_layout p_altText p_basicColor p_rtsInterface ]
  (let [o (JR/alloc 'TechnologyRTSInterfaceImageItem)] (jinit_6 o p_label p_img p_layout p_altText p_basicColor p_rtsInterface) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil) l_fontHeight (volatile! nil) l_imageHeight (volatile! nil) l_image (volatile! nil)]
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (vreset! l_fontHeight (JR/invoke @l_font :jm_getHeight_0))
        (vreset! l_imageHeight 0)
        (vreset! l_image (JR/invoke this :jm_getImage_0))
        (if (not (JR/eq @l_image (JR/sget 'NullImage "NULL_IMAGE")))
            (do
            (vreset! l_imageHeight (JR/invoke @l_image :jm_getHeight_0))))
        (JR/fset this :adjustedCostLabelY (- (JR/add (- (JR/fget this :yOffset)) @l_imageHeight) (JR/imul 3 @l_fontHeight)))
        (JR/fset this :adjustedCostY (- (JR/add (- (JR/fget this :yOffset)) @l_imageHeight) (JR/imul 2 @l_fontHeight)))
        (JR/fset this :adjustedCostX (int (JR/unchecked-add 2 (JR/imul (JR/slength (JR/fget this :DOLLAR)) (int (JR/unchecked-subtract @l_fontHeight 1))))))
        (JR/fset this :adjustedLevelY (- (JR/add (- (JR/fget this :yOffset)) @l_imageHeight) @l_fontHeight))
        (JR/fset this :adjustedLevelX (int (JR/unchecked-add 2 (JR/imul (JR/slength (JR/fget this :LEVEL)) (int (JR/unchecked-subtract @l_fontHeight 1))))))
        (JR/fset this :myFontProcessor (JR/scall 'MyFontProcessor :jm_getInstance_0))))
(JR/signature 'TechnologyRTSInterfaceImageItem :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_getRtsInterface_0 [this]
  (let []
        (JR/fget this :rtsInterface)))

    
(defn jm_update_0 [this]
  (let []
        (JR/fset this :costString (JR/invoke (JR/fget this :primitiveLongUtil) :jm_getCharArray_1 (JR/invoke (JR/invoke this :jm_getRtsInterface_0) :jm_getUpgradeCost_0)))
        (JR/fset this :levelString (JR/invoke (JR/fget this :primitiveLongUtil) :jm_getCharArray_1 (JR/invoke (JR/invoke this :jm_getRtsInterface_0) :jm_getLevel_0)))))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_xa (volatile! nil)]
        (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 @l_graphics)
        (JR/invoke-super 'ABCustomImageItem this :jm_paintXY_3 @l_graphics @l_x @l_y)
        (vreset! l_xa (int (JR/unchecked-add @l_x 2)))
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :COST) @l_xa (int (JR/unchecked-add @l_y (JR/fget this :adjustedCostLabelY))) 0)
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :DOLLAR) @l_xa (int (JR/unchecked-add @l_y (JR/fget this :adjustedCostY))) 0)
        (JR/invoke @l_graphics :jm_drawChars_6 (JR/fget this :costString) 0 (JR/fget this :costLength) (int (JR/unchecked-add @l_x (JR/fget this :adjustedCostX))) (int (JR/unchecked-add @l_y (JR/fget this :adjustedCostY))) 0)
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :LEVEL) @l_xa (int (JR/unchecked-add @l_y (JR/fget this :adjustedLevelY))) 0)
        (JR/invoke @l_graphics :jm_drawChars_6 (JR/fget this :levelString) 0 (JR/fget this :levelLength) (int (JR/unchecked-add @l_x (JR/fget this :adjustedLevelX))) (int (JR/unchecked-add @l_y (JR/fget this :adjustedLevelY))) 0)))
(JR/signature 'TechnologyRTSInterfaceImageItem :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



