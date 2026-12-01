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
;; package views.generic.inventory

(ns InventorySearchUtil (:require-macros [JR]))

(JR/register 'InventorySearchUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InventorySearchUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonPhoneStrings nil)
  (JR/fdefault this :basicItemData nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonPhoneStrings (JR/scall 'CommonPhoneStrings :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InventorySearchUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InventorySearchUtil/jstatic_instance)))

    
(defn jm_getBasicItemIdColumn_1 [this p_searchRequest]
  (let [ l_searchRequest (volatile! p_searchRequest) l_inventoryEntityInterface (volatile! nil) l_storeFrontInterface (volatile! nil) l_inventorySearchUtil (volatile! nil) l_column (volatile! nil) l_subStoreVector (volatile! nil) l_size (volatile! nil) l_subStore (volatile! nil) l_substoreIdColumn (volatile! nil) l_index (volatile! nil)]
        (vreset! l_inventoryEntityInterface (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
        (vreset! l_storeFrontInterface (JR/invoke @l_searchRequest :jm_getStoreFront_0))
        (vreset! l_inventorySearchUtil (JR/scall 'InventoryColumnUtil :jm_getInstance_0))
        (vreset! l_column (JR/invoke @l_inventorySearchUtil :jm_getColumnWhereLike_3 @l_inventoryEntityInterface (JR/invoke @l_storeFrontInterface :jm_getCategoryPath_0) (JR/fget (JR/fget this :basicItemData) :ID)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Items Found: ") (JR/s (JR/invoke @l_column :jm_size_0))) this "search")))
        (vreset! l_subStoreVector (JR/invoke @l_storeFrontInterface :jm_getSubStores_0))
        (vreset! l_size (JR/invoke @l_subStoreVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_subStore (JR/invoke @l_subStoreVector :jm_get_1 @l_index))
            (vreset! l_substoreIdColumn (JR/invoke @l_inventorySearchUtil :jm_getColumnWhereLike_3 @l_inventoryEntityInterface @l_subStore (JR/fget (JR/fget this :basicItemData) :ID)))
            (JR/invoke @l_column :jm_addAllList_1 @l_substoreIdColumn)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Items Found Including SubStores: ") (JR/s (JR/invoke @l_column :jm_size_0))) this "search")))
        @l_column))
(JR/signature 'InventorySearchUtil :jm_getBasicItemIdColumn_1 "Lorg/allbinary/logic/control/search/SearchRequest;" 'jm_getBasicItemIdColumn_1)

    
(defn jm_getNoResults_2 [this p_viewDocumentInterface p_inventoryNode]
  (let [ l_viewDocumentInterface (volatile! p_viewDocumentInterface) l_inventoryNode (volatile! p_inventoryNode) l_success (volatile! nil)]
        (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) (JR/sget 'SearchData "TOTAL_NUMBER_PAGES") (JR/fget (JR/fget this :commonPhoneStrings) :ZERO)))
        (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) (JR/sget 'SearchData "TOTAL_NUMBER_ITEMS") (JR/fget (JR/fget this :commonPhoneStrings) :ZERO)))
        (vreset! l_success (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "No Results Xml: ") (JR/s @l_success)) this "search")))
        @l_success))
(JR/signature 'InventorySearchUtil :jm_getNoResults_2 "Lorg/allbinary/logic/visual/transform/data/TransformDocumentInterface;Lorg/w3c/dom/Node;" 'jm_getNoResults_2)

    
(defn jm_search_3 [this p_abeClientInformation p_searchRequest p_column]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_searchRequest (volatile! p_searchRequest) l_column (volatile! p_column) l_inventoryEntityInterface (volatile! nil) l_searchParams (volatile! nil) l_startPage (volatile! nil) l_endPage (volatile! nil) l_pageLength (volatile! nil) l_savedPagesInRange (volatile! nil) l_columnValueHashMap (volatile! nil) l_keyword (volatile! nil) l_stringBuffer (volatile! nil) l_MAXPAGES (volatile! nil) l_productListingPages (volatile! nil) l_documents (volatile! nil) l_inventoryNodes (volatile! nil) l_lastPage (volatile! nil) l_numberOfResultsOnCurrentPage (volatile! nil) l_numberOfResults (volatile! nil) l_viewDocumentInterface (volatile! nil) l_inventoryNode (volatile! nil) l_currentPage (volatile! nil) l_size (volatile! nil) l_product (volatile! nil) l_itemInterface (volatile! nil) l_keywords (volatile! nil) l_itemNode (volatile! nil) l_index (volatile! nil) l_tempDocument (volatile! nil) l_pageIndex (volatile! nil) l_success (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_inventoryEntityInterface (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
            (vreset! l_searchParams (JR/invoke @l_searchRequest :jm_getParams_0))
            (vreset! l_startPage (JR/invoke (JR/invoke @l_searchParams :jm_getStartPageInt_0) :jm_intValue_0))
            (vreset! l_endPage (JR/invoke (JR/invoke @l_searchParams :jm_getEndPageInt_0) :jm_intValue_0))
            (vreset! l_pageLength (JR/invoke (JR/invoke @l_searchParams :jm_getLengthInt_0) :jm_intValue_0))
            (vreset! l_savedPagesInRange 0)
            (vreset! l_columnValueHashMap (JR/invoke @l_searchParams :jm_get_0))
            (vreset! l_keyword (JR/invoke (Replace/jnew_2 "-" (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_all_1 (JR/invoke @l_columnValueHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :KEYWORDS))))
            (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_keyword)
                (do
                (JR/jreturn nil)))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (>= @l_startPage 0)
                (do
                (if (== @l_pageLength 0)
                    (do
                    (vreset! l_pageLength (JR/sget 'SearchData "DEFAULT_PAGE_LENGTH"))))
                (vreset! l_MAXPAGES 100)
                (vreset! l_productListingPages (JR/anew "String" 1 @l_MAXPAGES))
                (vreset! l_documents (JR/anew "Object" 1 @l_MAXPAGES))
                (vreset! l_inventoryNodes (JR/anew "Object" 1 @l_MAXPAGES))
                (vreset! l_keyword (JR/invoke @l_keyword :jm_toUpperCase_0))
                (vreset! l_lastPage (int (JR/unchecked-negate (JR/c2i 1))))
                (vreset! l_numberOfResultsOnCurrentPage 0)
                (vreset! l_numberOfResults 0)
                (vreset! l_viewDocumentInterface (JR/scall 'TransformStoreDocumentFactory :jm_getInstance_1 @l_searchRequest))
                (vreset! l_inventoryNode (JR/invoke (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) :jm_createElement_1 (JR/sget 'InventoryData "INVENTORY")))
                (JR/invoke (JR/invoke @l_viewDocumentInterface :jm_getBaseNode_0) :jm_appendChild_1 @l_inventoryNode)
                (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) (JR/sget 'SearchData "PAGE") (JR/to-string-of (long @l_startPage))))
                (if (some? (JR/invoke @l_searchRequest :jm_getFileBaseName_0))
                    (do
                    (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/invoke @l_searchRequest :jm_getFileBaseNameNode_1 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0)))))
                (vreset! l_currentPage (int (JR/unchecked-negate (JR/c2i 1))))
                (vreset! l_size (JR/invoke @l_column :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor true false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_product (JR/new-string (JR/invoke @l_column :jm_get_1 @l_index)))
                    (vreset! l_itemInterface (JR/invoke @l_inventoryEntityInterface :jm_getItem_1 @l_product))
                    (vreset! l_keywords (JR/invoke @l_itemInterface :jm_getKeywords_0))
                    (vreset! l_keywords (JR/invoke @l_keywords :jm_toUpperCase_0))
                    (if (not (== (JR/invoke @l_keywords :jm_indexOf_1 @l_keyword) (int (JR/unchecked-negate (JR/c2i 1)))))
                        (do
                        (if (and (>= (int (JR/unchecked-add @l_currentPage 1)) @l_startPage) (<= (int (JR/unchecked-add @l_currentPage 1)) @l_endPage))
                            (do
                            (vreset! l_itemNode (JR/invoke (BasicItemView/jnew_2 @l_itemInterface (BasicArrayListD/jnew_0)) :jm_toXmlNode_1 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0)))
                            (JR/invoke @l_itemNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) (JR/sget 'BasketData "ITEMTOTALINBASKET") (JR/fget (JR/fget this :commonPhoneStrings) :ONE)))
                            (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/invoke @l_itemNode :jm_cloneNode_1 true))))
                        (vreset! l_currentPage (int (JR/unchecked-subtract (JR/idiv (int (JR/unchecked-add @l_numberOfResults 1)) @l_pageLength) 1)))
                        (JR/vinc l_numberOfResultsOnCurrentPage 1 :int false)
                        (if (< @l_lastPage @l_currentPage)
                            (do
                            (if (and (>= @l_currentPage @l_startPage) (<= @l_currentPage @l_endPage))
                                (do
                                (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) (JR/sget 'SearchData "TOTAL_NUMBER_ITEMS_ON_THIS_PAGE") (JR/to-string-of (long @l_numberOfResultsOnCurrentPage))))
                                (JR/aset* @l_documents @l_currentPage (JR/invoke @l_viewDocumentInterface :jm_getDoc_0))
                                (JR/aset* @l_inventoryNodes @l_currentPage @l_inventoryNode)
                                (JR/vinc l_savedPagesInRange 1 :int false)
                                (vreset! l_viewDocumentInterface (JR/scall 'TransformStoreDocumentFactory :jm_getInstance_1 @l_searchRequest))
                                (vreset! l_inventoryNode (JR/invoke (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) :jm_createElement_1 (JR/sget 'InventoryData "INVENTORY")))
                                (JR/invoke (JR/invoke @l_viewDocumentInterface :jm_getBaseNode_0) :jm_appendChild_1 @l_inventoryNode)
                                (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) (JR/sget 'SearchData "PAGE") (JR/to-string-of (long (int (JR/unchecked-add @l_currentPage 1))))))
                                (if (some? (JR/invoke @l_searchRequest :jm_getFileBaseName_0))
                                    (do
                                    (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/invoke @l_searchRequest :jm_getFileBaseNameNode_1 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0)))))))
                            (vreset! l_lastPage @l_currentPage)
                            (vreset! l_numberOfResultsOnCurrentPage 0)))
                        (JR/vinc l_numberOfResults 1 :int false)
                        (if (>= @l_lastPage (int (JR/unchecked-subtract @l_MAXPAGES 1)))
                            (do
                            (JR/jbreak)))))))
                (if (and (> @l_numberOfResultsOnCurrentPage 0) (and (>= (int (JR/unchecked-add @l_currentPage 1)) @l_startPage) (<= (int (JR/unchecked-add @l_currentPage 1)) @l_endPage)))
                    (do
                    (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0) (JR/sget 'SearchData "TOTAL_NUMBER_ITEMS_ON_THIS_PAGE") (JR/to-string-of (long (int (JR/unchecked-subtract @l_numberOfResultsOnCurrentPage 1))))))
                    (JR/aset* @l_documents (int (JR/unchecked-add @l_lastPage 1)) (JR/invoke @l_viewDocumentInterface :jm_getDoc_0))
                    (JR/aset* @l_inventoryNodes (int (JR/unchecked-add @l_lastPage 1)) @l_inventoryNode)
                    (JR/vinc l_savedPagesInRange 1 :int false)))
                (if (> @l_numberOfResultsOnCurrentPage 0)
                    (do
                    (JR/vinc l_lastPage 1 :int false)))
                (if (> @l_endPage (int (JR/unchecked-subtract @l_MAXPAGES 1)))
                    (do
                    (vreset! l_endPage (int (JR/unchecked-subtract @l_MAXPAGES 1)))))
                (do (vreset! l_index @l_startPage)
                    (JR/jfor false false (<= @l_index @l_endPage) (do (JR/vinc l_index 1 :int false))
                    (if (<= @l_index @l_lastPage)
                        (do
                        (vreset! l_tempDocument (JR/aget* @l_documents @l_index))
                        (JR/invoke (JR/aget* @l_inventoryNodes @l_index) :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_tempDocument (JR/sget 'SearchData "TOTAL_NUMBER_PAGES") (JR/to-string-of (long (int (JR/unchecked-add @l_lastPage 1))))))
                        (JR/invoke (JR/aget* @l_inventoryNodes @l_index) :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_tempDocument (JR/sget 'SearchData "TOTAL_NUMBER_ITEMS") (JR/to-string-of (long @l_numberOfResults))))
                        (do (vreset! l_pageIndex 0)
                            (JR/jfor false false (<= @l_pageIndex @l_lastPage) (do (JR/vinc l_pageIndex 1 :int false))
                            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_searchRequest :jm_getFileBaseName_0))
                            (if (> (JR/invoke @l_stringBuffer :jm_length_0) 0)
                                (do
                                (if (not (== @l_pageIndex 0))
                                    (do
                                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/s @l_pageIndex))))
                                (JR/invoke (JR/aget* @l_inventoryNodes @l_index) :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_4 @l_tempDocument (JR/sget 'SearchData "PAGE_INFO") (JR/s @l_pageIndex) (JR/to-string-of @l_stringBuffer))))
                                (do
                                (JR/invoke (JR/aget* @l_inventoryNodes @l_index) :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_4 @l_tempDocument (JR/sget 'SearchData "PAGE_INFO") (JR/s @l_pageIndex) (JR/sget 'SearchData "SEARCH")))))))
                        (vreset! l_success (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_tempDocument))
                        (JR/aset* @l_productListingPages @l_index (JR/invoke (StoreTransformer/jnew_2 @l_abeClientInformation (TransformInfoHttpSearch/jnew_1 @l_searchRequest)) :jm_translate_1 @l_success))))))
                (if (== @l_savedPagesInRange 0)
                    (do
                    (vreset! l_result (JR/invoke this :jm_getNoResults_2 @l_viewDocumentInterface @l_inventoryNode))
                    (JR/aset* @l_productListingPages 0 (JR/invoke (StoreTransformer/jnew_2 @l_abeClientInformation (TransformInfoHttpSearch/jnew_1 @l_searchRequest)) :jm_translate_1 @l_result))))
                (JR/jreturn @l_productListingPages))
                (do
                (JR/jreturn nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "search" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'InventorySearchUtil :jm_search_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/control/search/SearchRequest;Lorg/allbinary/util/BasicArrayList;" 'jm_search_3)



