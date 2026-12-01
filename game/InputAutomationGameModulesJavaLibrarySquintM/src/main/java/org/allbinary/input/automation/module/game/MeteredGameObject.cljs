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
;; package org.allbinary.input.automation.module.game

(ns MeteredGameObject (:require-macros [JR]))

(JR/register 'MeteredGameObject nil '[MeteredGameObjectInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ratios nil)
  (JR/fdefault this :good false)
  (JR/fdefault this :dropping false)
  (JR/fdefault this :minX nil)
  (JR/fdefault this :maxX nil)
  (JR/fdefault this :y nil)
  (JR/fdefault this :size nil)
  (JR/fdefault this :RATIOS_LABEL nil)
  (JR/fdefault this :IS_GOOD_LABEL nil)
  (JR/fdefault this :IS_DROPPPING_LABEL nil)
    (JR/fset this :good false)
    (JR/fset this :dropping false)
    (JR/fset this :RATIOS_LABEL "Ratios: ")
    (JR/fset this :IS_GOOD_LABEL "isGood: ")
    (JR/fset this :IS_DROPPPING_LABEL "isDropping: ")
  this)

    
(defn jinit_4 [this p_bufferedImage p_minX p_maxX p_y]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_minX (volatile! p_minX) l_maxX (volatile! p_maxX) l_y (volatile! p_y) l_nominator (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke this :jm_setRatios_1 (JR/anew "Object" 1 (JR/alen @l_bufferedImage)))
        (JR/invoke this :jm_setMinX_1 @l_minX)
        (JR/invoke this :jm_setMaxX_1 @l_maxX)
        (JR/invoke this :jm_setY_1 @l_y)
        (JR/invoke this :jm_setSize_1 (- @l_maxX @l_minX))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_bufferedImage)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nominator (JR/scall 'GraphicsAnalysisUtil :jm_getNominator_4 (JR/aget* @l_bufferedImage @l_index) (JR/invoke this :jm_getMinX_0) (JR/invoke this :jm_getMaxX_0) (JR/invoke this :jm_getY_0)))
            (JR/aset* (JR/invoke this :jm_getRatios_0) @l_index (double (/ (double @l_nominator) (JR/invoke this :jm_getSize_0))))))
        (if (> (JR/invoke (JR/aget* (JR/invoke this :jm_getRatios_0) (int (JR/unchecked-subtract (JR/alen @l_bufferedImage) 1))) :jm_doubleValue_0) (double (JR/c2i 0.93)))
            (do
            (JR/invoke this :jm_setGood_1 true))
            (do
            (JR/invoke this :jm_setGood_1 false)))
        (if (< (JR/invoke (JR/aget* (JR/invoke this :jm_getRatios_0) (int (JR/unchecked-subtract (JR/alen @l_bufferedImage) 1))) :jm_doubleValue_0) (JR/invoke (JR/aget* (JR/invoke this :jm_getRatios_0) 0) :jm_doubleValue_0))
            (do
            (JR/invoke this :jm_setDropping_1 true))
            (do
            (JR/invoke this :jm_setDropping_1 false))))
  this)

(defn jnew_4 [p_bufferedImage p_minX p_maxX p_y ]
  (let [o (JR/alloc 'MeteredGameObject)] (jinit_4 o p_bufferedImage p_minX p_maxX p_y) o))

    
(defn jm_isGood_0 [this]
  (let []
        (JR/fget this :good)))

    
(defn jm_setGood_1 [this p_good]
  (let [ l_good (volatile! p_good)]
        (JR/fset this :good @l_good)))
(JR/signature 'MeteredGameObject :jm_setGood_1 "Z" 'jm_setGood_1)

    
(defn jm_isDropping_0 [this]
  (let []
        (JR/fget this :dropping)))

    
(defn jm_setDropping_1 [this p_dropping]
  (let [ l_dropping (volatile! p_dropping)]
        (JR/fset this :dropping @l_dropping)))
(JR/signature 'MeteredGameObject :jm_setDropping_1 "Z" 'jm_setDropping_1)

    
(defn jm_getRatios_0 [this]
  (let []
        (JR/fget this :ratios)))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_commonSeps (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :RATIOS_LABEL))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen (JR/invoke this :jm_getRatios_0))) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/aget* (JR/invoke this :jm_getRatios_0) @l_index)))
            (if (< @l_index (int (JR/unchecked-subtract (JR/alen (JR/invoke this :jm_getRatios_0)) 1)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :COMMA_SEP))))))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IS_GOOD_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isGood_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IS_DROPPPING_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isDropping_0))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_setRatios_1 [this p_ratios]
  (let [ l_ratios (volatile! p_ratios)]
        (JR/fset this :ratios @l_ratios)))
(JR/signature 'MeteredGameObject :jm_setRatios_1 "[Ljava/lang/Double;" 'jm_setRatios_1)

    
(defn jm_getMinX_0 [this]
  (let []
        (JR/fget this :minX)))

    
(defn jm_setMinX_1 [this p_minX]
  (let [ l_minX (volatile! p_minX)]
        (JR/fset this :minX @l_minX)))
(JR/signature 'MeteredGameObject :jm_setMinX_1 "Ljava/lang/Integer;" 'jm_setMinX_1)

    
(defn jm_getMaxX_0 [this]
  (let []
        (JR/fget this :maxX)))

    
(defn jm_setMaxX_1 [this p_maxX]
  (let [ l_maxX (volatile! p_maxX)]
        (JR/fset this :maxX @l_maxX)))
(JR/signature 'MeteredGameObject :jm_setMaxX_1 "Ljava/lang/Integer;" 'jm_setMaxX_1)

    
(defn jm_getY_0 [this]
  (let []
        (JR/fget this :y)))

    
(defn jm_setY_1 [this p_y]
  (let [ l_y (volatile! p_y)]
        (JR/fset this :y @l_y)))
(JR/signature 'MeteredGameObject :jm_setY_1 "Ljava/lang/Integer;" 'jm_setY_1)

    
(defn jm_getSize_0 [this]
  (let []
        (JR/fget this :size)))

    
(defn jm_setSize_1 [this p_size]
  (let [ l_size (volatile! p_size)]
        (JR/fset this :size @l_size)))
(JR/signature 'MeteredGameObject :jm_setSize_1 "Ljava/lang/Integer;" 'jm_setSize_1)



