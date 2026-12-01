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
;; package org.allbinary.logic.visual.dhtml.html.table

(ns HtmlTable (:require-macros [JR]))

(JR/register 'HtmlTable 'HtmlTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :END nil)
  (JR/fdefault this :START nil)
  (JR/fdefault this :ENDTAG nil)
  (JR/fdefault this :CLASS nil)
  (JR/fdefault this :DIRECTION nil)
  (JR/fdefault this :ID nil)
  (JR/fdefault this :LANG nil)
  (JR/fdefault this :UNITS nil)
  (JR/fdefault this :BORDER nil)
  (JR/fdefault this :CELLPADDING nil)
  (JR/fdefault this :CELLSPACING nil)
  (JR/fdefault this :COLS nil)
  (JR/fdefault this :FLOAT nil)
  (JR/fdefault this :FRAME nil)
  (JR/fdefault this :RULES nil)
  (JR/fdefault this :STYLE nil)
  (JR/fdefault this :BORDERCOLLAPSE nil)
  (JR/fdefault this :numberOfColumns 0)
  (JR/fdefault this :before nil)
  (JR/fdefault this :border nil)
  (JR/fdefault this :cellpadding nil)
  (JR/fdefault this :cellspacing nil)
  (JR/fdefault this :style nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :after nil)
  (JR/fdefault this :htmlRowsVector nil)
    (JR/fset this :END ">")
    (JR/fset this :START "<table ")
    (JR/fset this :ENDTAG "</table>")
    (JR/fset this :CLASS "class")
    (JR/fset this :DIRECTION "dir")
    (JR/fset this :ID "id")
    (JR/fset this :LANG "lang")
    (JR/fset this :UNITS "units")
    (JR/fset this :BORDER "border")
    (JR/fset this :CELLPADDING "cellpadding")
    (JR/fset this :CELLSPACING "cellspacing")
    (JR/fset this :COLS "cols")
    (JR/fset this :FLOAT "float")
    (JR/fset this :FRAME "frame")
    (JR/fset this :RULES "rules")
    (JR/fset this :STYLE "style")
    (JR/fset this :BORDERCOLLAPSE "border-collapse: collapse")
    (JR/fset this :numberOfColumns 0)
  this)

    
(defn jinit_4 [this p_before p_cellpadding p_cellspacing p_after]
  (let [ l_before (volatile! p_before) l_cellpadding (volatile! p_cellpadding) l_cellspacing (volatile! p_cellspacing) l_after (volatile! p_after)]
    (HtmlTag/jinit_0 this) (jinitfields this)
        (JR/fset this :before @l_before)
        (JR/fset this :cellpadding @l_cellpadding)
        (JR/fset this :cellspacing @l_cellspacing)
        (JR/fset this :after @l_after)
        (JR/fset this :htmlRowsVector (BasicArrayListD/jnew_0))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :BORDER) (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :CELLPADDING) (JR/fget this :cellpadding))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :CELLSPACING) (JR/fget this :cellspacing))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :STYLE) (JR/fget this :BORDERCOLLAPSE)))
  this)

(defn jnew_4 [p_before p_cellpadding p_cellspacing p_after ]
  (let [o (JR/alloc 'HtmlTable)] (jinit_4 o p_before p_cellpadding p_cellspacing p_after) o))

    
(defn jm_addRow_1 [this p_htmlRow]
  (let [ l_htmlRow (volatile! p_htmlRow)]
        (if (< (JR/fget this :numberOfColumns) (JR/invoke @l_htmlRow :jm_getNumberOfColumns_0))
            (do
            (JR/fset this :numberOfColumns (JR/invoke @l_htmlRow :jm_getNumberOfColumns_0))))
        (JR/invoke (JR/fget this :htmlRowsVector) :jm_add_1 @l_htmlRow)))
(JR/signature 'HtmlTable :jm_addRow_1 "Lorg/allbinary/logic/visual/dhtml/html/table/HtmlRow;" 'jm_addRow_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringUtil (volatile! nil) l_result (volatile! nil) l_attributeKeys (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_i (volatile! nil) l_size (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_result (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_attributeKeys (JR/invoke (JR/invoke (JR/fget this :otherAttributes) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_result (JR/fget this :before))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :START))))
        (vreset! l_result (str (JR/s @l_result) (JR/s " ")))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i (JR/alen @l_attributeKeys)) (do (JR/vinc l_i 1 :int false))
            (vreset! l_key (JR/aget* @l_attributeKeys @l_i))
            (vreset! l_value (JR/invoke (JR/fget this :otherAttributes) :jm_get_1 @l_key))
            (if (and (some? @l_value) (not (== (JR/invoke @l_value :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0)))
                (do
                (vreset! l_result (str (JR/s @l_result) (JR/s @l_key)))
                (vreset! l_result (str (JR/s @l_result) (JR/s "=\"")))
                (vreset! l_result (str (JR/s @l_result) (JR/s @l_value)))
                (vreset! l_result (str (JR/s @l_result) (JR/s "\" ")))))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :END))))
        (vreset! l_size (JR/invoke (JR/fget this :htmlRowsVector) :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_result (str (JR/s @l_result) (JR/s (JR/to-string-of (JR/invoke (JR/fget this :htmlRowsVector) :jm_get_1 @l_i)))))
            (vreset! l_result (str (JR/s @l_result) (JR/s " ")))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :ENDTAG))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :after))))
        @l_result))



