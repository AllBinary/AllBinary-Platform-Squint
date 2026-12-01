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
;; package org.allbinary.media.image.analysis

(ns ColorRange (:require-macros [JR]))

(JR/register 'ColorRange nil '[ColorRangeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :minRed 0)
  (JR/fdefault this :maxRed 0)
  (JR/fdefault this :minGreen 0)
  (JR/fdefault this :maxGreen 0)
  (JR/fdefault this :minBlue 0)
  (JR/fdefault this :maxBlue 0)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :minRed 0)
        (JR/fset this :maxRed 0)
        (JR/fset this :minGreen 0)
        (JR/fset this :maxGreen 0)
        (JR/fset this :minBlue 0)
        (JR/fset this :maxBlue 0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ColorRange)] (jinit_0 o) o))

    
(defn jm_getMinRed_0 [this]
  (let []
        (JR/fget this :minRed)))

    
(defn jm_setMinRed_1 [this p_minRed]
  (let [ l_minRed (volatile! p_minRed)]
        (JR/fset this :minRed @l_minRed)))
(JR/signature 'ColorRange :jm_setMinRed_1 "I" 'jm_setMinRed_1)

    
(defn jm_getMaxRed_0 [this]
  (let []
        (JR/fget this :maxRed)))

    
(defn jm_setMaxRed_1 [this p_maxRed]
  (let [ l_maxRed (volatile! p_maxRed)]
        (JR/fset this :maxRed @l_maxRed)))
(JR/signature 'ColorRange :jm_setMaxRed_1 "I" 'jm_setMaxRed_1)

    
(defn jm_getMinGreen_0 [this]
  (let []
        (JR/fget this :minGreen)))

    
(defn jm_setMinGreen_1 [this p_minGreen]
  (let [ l_minGreen (volatile! p_minGreen)]
        (JR/fset this :minGreen @l_minGreen)))
(JR/signature 'ColorRange :jm_setMinGreen_1 "I" 'jm_setMinGreen_1)

    
(defn jm_getMaxGreen_0 [this]
  (let []
        (JR/fget this :maxGreen)))

    
(defn jm_setMaxGreen_1 [this p_maxGreen]
  (let [ l_maxGreen (volatile! p_maxGreen)]
        (JR/fset this :maxGreen @l_maxGreen)))
(JR/signature 'ColorRange :jm_setMaxGreen_1 "I" 'jm_setMaxGreen_1)

    
(defn jm_getMinBlue_0 [this]
  (let []
        (JR/fget this :minBlue)))

    
(defn jm_setMinBlue_1 [this p_minBlue]
  (let [ l_minBlue (volatile! p_minBlue)]
        (JR/fset this :minBlue @l_minBlue)))
(JR/signature 'ColorRange :jm_setMinBlue_1 "I" 'jm_setMinBlue_1)

    
(defn jm_getMaxBlue_0 [this]
  (let []
        (JR/fget this :maxBlue)))

    
(defn jm_setMaxBlue_1 [this p_maxBlue]
  (let [ l_maxBlue (volatile! p_maxBlue)]
        (JR/fset this :maxBlue @l_maxBlue)))
(JR/signature 'ColorRange :jm_setMaxBlue_1 "I" 'jm_setMaxBlue_1)

    
(defn jm_isInRange_1 [this p_color]
  (let [ l_color (volatile! p_color)]
        (if (and (and (and (and (and (>= (JR/invoke @l_color :jm_getRed_0) (JR/invoke this :jm_getMinRed_0)) (<= (JR/invoke @l_color :jm_getRed_0) (JR/invoke this :jm_getMaxRed_0))) (>= (JR/invoke @l_color :jm_getGreen_0) (JR/invoke this :jm_getMinGreen_0))) (<= (JR/invoke @l_color :jm_getGreen_0) (JR/invoke this :jm_getMaxGreen_0))) (>= (JR/invoke @l_color :jm_getBlue_0) (JR/invoke this :jm_getMinBlue_0))) (<= (JR/invoke @l_color :jm_getBlue_0) (JR/invoke this :jm_getMaxBlue_0)))
            (do
            true)
            (do
            false))))
(JR/signature 'ColorRange :jm_isInRange_1 "Ljava/awt/Color;" 'jm_isInRange_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "getMinRed(): ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getMinRed_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "getMaxRed(): ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getMaxRed_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "getMinGreen(): ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getMinGreen_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "getMaxGreen(): ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getMaxGreen_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "getMinBlue(): ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getMinGreen_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "getMaxBlue(): ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getMaxBlue_0))
        (JR/to-string-of @l_stringBuffer)))



