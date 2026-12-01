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
;; package org.allbinary.logic.control.search

(ns SearchParams (:require-macros [JR]))

(JR/register 'SearchParams nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :columnsAndSearchValues nil)
  (JR/fdefault this :order nil)
  (JR/fdefault this :sortBy nil)
  (JR/fdefault this :listLength nil)
  (JR/fdefault this :startPage nil)
  (JR/fdefault this :endPage nil)
  this)

    
(defn jinit_1 [this p_request]
  (let [ l_request (volatile! p_request) l_page (volatile! nil) l_index (volatile! nil) l_columnName (volatile! nil) l_columnValue (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :columnsAndSearchValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke this :jm_setLength_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'SearchData "LENGTH")))
        (JR/invoke this :jm_setOrder_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'SearchData "ORDER")))
        (vreset! l_page (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'SearchData "PAGE")))
        (JR/invoke this :jm_setStartPage_1 @l_page)
        (JR/invoke this :jm_setEndPage_1 @l_page)
        (JR/invoke this :jm_setSortBy_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'SearchData "SORTBY")))
        (vreset! l_index 0)
        (vreset! l_columnName (JR/invoke @l_request :jm_getParameter_1 (str (JR/s (JR/sget 'SearchData "COLUMNNAME")) (JR/s "[0]"))))
        (vreset! l_columnValue (JR/invoke @l_request :jm_getParameter_1 (str (JR/s (JR/sget 'SearchData "COLUMNVALUE")) (JR/s "[0]"))))
        (JR/jwhile false false (some? @l_columnName)
            (JR/invoke this :jm_add_2 @l_columnName @l_columnValue)
            (JR/vinc l_index 1 :int false)
            (vreset! l_columnName (JR/invoke @l_request :jm_getParameter_1 (str (JR/s (str (JR/s (str (JR/s (JR/sget 'SearchData "COLUMNNAME")) (JR/s "["))) (JR/s @l_index))) (JR/s "]"))))
            (vreset! l_columnValue (JR/invoke @l_request :jm_getParameter_1 (str (JR/s (str (JR/s (str (JR/s (JR/sget 'SearchData "COLUMNVALUE")) (JR/s "["))) (JR/s @l_index))) (JR/s "]"))))))
  this)

(defn jnew_1 [p_request ]
  (let [o (JR/alloc 'SearchParams)] (jinit_1 o p_request) o))

    
(defn jm_add_2 [this p_column p_value]
  (let [ l_column (volatile! p_column) l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :columnsAndSearchValues) :jm_put_2 @l_column @l_value)))
(JR/signature 'SearchParams :jm_add_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_add_2)

    
(defn jm_setOrder_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :order @l_value)))
(JR/signature 'SearchParams :jm_setOrder_1 "Ljava/lang/String;" 'jm_setOrder_1)

    
(defn jm_setSortBy_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :sortBy @l_value)))
(JR/signature 'SearchParams :jm_setSortBy_1 "Ljava/lang/String;" 'jm_setSortBy_1)

    
(defn jm_setLength_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :listLength @l_value)))
(JR/signature 'SearchParams :jm_setLength_1 "Ljava/lang/String;" 'jm_setLength_1)

    
(defn jm_setStartPage_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :startPage @l_value)))
(JR/signature 'SearchParams :jm_setStartPage_1 "Ljava/lang/String;" 'jm_setStartPage_1)

    
(defn jm_setEndPage_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :endPage @l_value)))
(JR/signature 'SearchParams :jm_setEndPage_1 "Ljava/lang/String;" 'jm_setEndPage_1)

    
(defn jm_get_0 [this]
  (let []
        (JR/fget this :columnsAndSearchValues)))

    
(defn jm_getOrder_0 [this]
  (let []
        (JR/fget this :order)))

    
(defn jm_getSortBy_0 [this]
  (let []
        (JR/fget this :sortBy)))

    
(defn jm_getLength_0 [this]
  (let []
        (JR/fget this :listLength)))

    
(defn jm_getLengthInt_0 [this]
  (let []
        (if (some? (JR/fget this :listLength))
            (do
            (long (JR/fget this :listLength)))
            (do
            (long 0)))))

    
(defn jm_getStartPage_0 [this]
  (let []
        (JR/fget this :startPage)))

    
(defn jm_getEndPage_0 [this]
  (let []
        (JR/fget this :endPage)))

    
(defn jm_getStartPageInt_0 [this]
  (let []
        (if (some? (JR/fget this :startPage))
            (do
            (long (JR/fget this :startPage)))
            (do
            (long 0)))))

    
(defn jm_getEndPageInt_0 [this]
  (let []
        (if (some? (JR/fget this :endPage))
            (do
            (long (JR/fget this :endPage)))
            (do
            (long 0)))))

    
(defn jm_getParamsNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_paramsNode (volatile! nil)]
        (vreset! l_paramsNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'SearchData "PARAMS") (JR/sget 'SearchData "PARAMS")))
        (JR/invoke @l_paramsNode :jm_appendChild_1 (JR/invoke this :jm_getFieldsNode_1 @l_document))
        (JR/invoke @l_paramsNode :jm_appendChild_1 (JR/invoke this :jm_getOrderNode_1 @l_document))
        (JR/invoke @l_paramsNode :jm_appendChild_1 (JR/invoke this :jm_getSortByNode_1 @l_document))
        (JR/invoke @l_paramsNode :jm_appendChild_1 (JR/invoke this :jm_getLengthNode_1 @l_document))
        @l_paramsNode))
(JR/signature 'SearchParams :jm_getParamsNode_1 "Lorg/w3c/dom/Document;" 'jm_getParamsNode_1)

    
(defn jm_getFieldsNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_fieldsNode (volatile! nil) l_set (volatile! nil) l_searchValueArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_searchValue (volatile! nil) l_index (volatile! nil)]
        (vreset! l_fieldsNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'SearchData "FIELDS") (JR/to-string-of (long (JR/invoke (JR/fget this :columnsAndSearchValues) :jm_size_0)))))
        (vreset! l_set (JR/invoke (JR/fget this :columnsAndSearchValues) :jm_keySet_0))
        (vreset! l_searchValueArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_searchValueArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_key (JR/aget* @l_searchValueArray @l_index))
            (vreset! l_searchValue (JR/invoke (JR/fget this :columnsAndSearchValues) :jm_get_1 @l_key))
            (JR/invoke @l_fieldsNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_4 @l_document (JR/sget 'SearchData "FIELD") @l_key (JR/scall 'ToDomHelper :jm_convertNull_1 @l_searchValue)))))
        @l_fieldsNode))
(JR/signature 'SearchParams :jm_getFieldsNode_1 "Lorg/w3c/dom/Document;" 'jm_getFieldsNode_1)

    
(defn jm_getOrderNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'SearchData "ORDER") (JR/scall 'ToDomHelper :jm_convertNull_1 (JR/invoke this :jm_getOrder_0)))))
(JR/signature 'SearchParams :jm_getOrderNode_1 "Lorg/w3c/dom/Document;" 'jm_getOrderNode_1)

    
(defn jm_getSortByNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'SearchData "SORTBY") (JR/scall 'ToDomHelper :jm_convertNull_1 (JR/invoke this :jm_getSortBy_0)))))
(JR/signature 'SearchParams :jm_getSortByNode_1 "Lorg/w3c/dom/Document;" 'jm_getSortByNode_1)

    
(defn jm_getLengthNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'SearchData "LENGTH") (JR/scall 'ToDomHelper :jm_convertNull_1 (JR/invoke this :jm_getLength_0)))))
(JR/signature 'SearchParams :jm_getLengthNode_1 "Lorg/w3c/dom/Document;" 'jm_getLengthNode_1)



