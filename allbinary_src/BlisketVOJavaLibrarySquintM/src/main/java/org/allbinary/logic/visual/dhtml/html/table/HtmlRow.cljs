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

(ns HtmlRow (:require-macros [JR]))

(JR/register 'HtmlRow 'HtmlTag '[])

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
  (JR/fdefault this :numberOfColumns 0)
  (JR/fdefault this :before nil)
  (JR/fdefault this :after nil)
  (JR/fdefault this :htmlCellsVector nil)
    (JR/fset this :END ">")
    (JR/fset this :START "<tr ")
    (JR/fset this :ENDTAG "</tr>")
    (JR/fset this :numberOfColumns 0)
  this)

    
(defn jinit_2 [this p_before p_after]
  (let [ l_before (volatile! p_before) l_after (volatile! p_after)]
    (HtmlTag/jinit_0 this) (jinitfields this)
        (JR/fset this :before (JR/new-string @l_before))
        (JR/fset this :after (JR/new-string @l_after))
        (JR/fset this :htmlCellsVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_2 [p_before p_after ]
  (let [o (JR/alloc 'HtmlRow)] (jinit_2 o p_before p_after) o))

    
(defn jm_addCell_1 [this p_htmlCell]
  (let [ l_htmlCell (volatile! p_htmlCell)]
        (JR/invoke (JR/fget this :htmlCellsVector) :jm_add_1 @l_htmlCell)
        (JR/finc this :numberOfColumns 1 :int false)))
(JR/signature 'HtmlRow :jm_addCell_1 "Lorg/allbinary/logic/visual/dhtml/html/table/HtmlCell;" 'jm_addCell_1)

    
(defn jm_getNumberOfColumns_0 [this]
  (let []
        (JR/fget this :numberOfColumns)))

    
(defn jm_toString_0 [this]
  (let [ l_stringUtil (volatile! nil) l_result (volatile! nil) l_attributeKeys (volatile! nil) l_attributeSize (volatile! nil) l_cellSize (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_result (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_attributeKeys (JR/invoke (JR/invoke (JR/fget this :otherAttributes) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_attributeSize (JR/alen @l_attributeKeys))
        (vreset! l_cellSize (JR/invoke (JR/fget this :htmlCellsVector) :jm_size_0))
        (vreset! l_result (JR/fget this :before))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :START))))
        (vreset! l_result (str (JR/s @l_result) (JR/s " ")))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_attributeSize) (do (JR/vinc l_i 1 :int false))
            (vreset! l_key (JR/aget* @l_attributeKeys @l_i))
            (vreset! l_value (JR/invoke (JR/fget this :otherAttributes) :jm_get_1 @l_key))
            (if (and (some? @l_value) (not (== (JR/invoke @l_value :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0)))
                (do
                (vreset! l_result (str (JR/s @l_result) (JR/s @l_key)))
                (vreset! l_result (str (JR/s @l_result) (JR/s "=\"")))
                (vreset! l_result (str (JR/s @l_result) (JR/s @l_value)))
                (vreset! l_result (str (JR/s @l_result) (JR/s "\" ")))))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :END))))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_cellSize) (do (JR/vinc l_i 1 :int false))
            (vreset! l_result (str (JR/s @l_result) (JR/s (JR/to-string-of (JR/invoke (JR/fget this :htmlCellsVector) :jm_get_1 @l_i)))))
            (vreset! l_result (str (JR/s @l_result) (JR/s " ")))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :ENDTAG))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :after))))
        @l_result))



