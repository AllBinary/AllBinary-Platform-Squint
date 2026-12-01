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

(ns InventorySearch (:require-macros [JR]))

(JR/register 'InventorySearch nil '[InventoryViewSearchInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :searchRequest nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_searchRequest]
  (let [ l_searchRequest (volatile! p_searchRequest)]
        nil (jinitfields this)
        (JR/fset this :searchRequest @l_searchRequest))
  this)

(defn jnew_1 [p_searchRequest ]
  (let [o (JR/alloc 'InventorySearch)] (jinit_1 o p_searchRequest) o))

    
(defn jm_searchSingleStaticPage_0 [this]
  (let [ l_storeFront (volatile! nil) l_searchParams (volatile! nil) l_columnValueHashMap (volatile! nil) l_file (volatile! nil) l_stringBuffer (volatile! nil) l_filePath (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_storeFront (JR/invoke (JR/fget this :searchRequest) :jm_getStoreFront_0))
            (vreset! l_searchParams (JR/invoke (JR/fget this :searchRequest) :jm_getParams_0))
            (vreset! l_columnValueHashMap (JR/invoke @l_searchParams :jm_get_0))
            (vreset! l_file (JR/invoke (StaticPagesEntity/jnew_0) :jm_getFile_2 (JR/invoke @l_storeFront :jm_getName_0) (JR/invoke (Replace/jnew_2 "-" (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_all_1 (JR/invoke @l_columnValueHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :KEYWORDS)))))
            (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_file)
                (do
                (JR/jreturn nil))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFront :jm_getCurrentHostName_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFront :jm_getCurrentHostNamePath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFront :jm_getStaticPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_file)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/fget this :searchRequest) :jm_getParams_0) :jm_getEndPage_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :DEFAULT))
                (vreset! l_filePath (JR/invoke (Replace/jnew_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE) "%20") :jm_all_1 (JR/to-string-of @l_stringBuffer)))
                (JR/jreturn @l_filePath))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "searchSingleStaticPage" @l_e)))
            (JR/jthrow (JR/jvm-new java.lang.Exception "Failed retrieve Single Product Page Static"))) :else (throw jt))))))))

    
(defn jm_searchSingleDynamicPage_0 [this]
  (let [ l_str (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_str (JR/invoke this :jm_search_0))
            (JR/jreturn (JR/aget* @l_str (JR/invoke (JR/invoke (JR/invoke (JR/fget this :searchRequest) :jm_getParams_0) :jm_getStartPageInt_0) :jm_intValue_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "searchSingleDynamicPage" @l_e)))
            (JR/jthrow (JR/jvm-new java.lang.Exception "Failed retrieve Single Product Page Dynamically"))) :else (throw jt))))))))

    
(defn jm_search_0 [this]
  (let [ l_abeClientInformation (volatile! nil) l_inventorySearchUtil (volatile! nil) l_vector (volatile! nil)]
        (vreset! l_abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
        (vreset! l_inventorySearchUtil (JR/scall 'InventorySearchUtil :jm_getInstance_0))
        (vreset! l_vector (JR/invoke @l_inventorySearchUtil :jm_getBasicItemIdColumn_1 (JR/fget this :searchRequest)))
        (JR/invoke @l_inventorySearchUtil :jm_search_3 @l_abeClientInformation (JR/fget this :searchRequest) @l_vector)))

    
(defn jm_getProduct_1 [this p_product]
  (let [ l_product (volatile! p_product) l_abeClientInformation (volatile! nil)]
        (vreset! l_abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
        (JR/invoke (JR/scall 'InventorySearchProductUtil :jm_getInstance_0) :jm_getProduct_3 @l_abeClientInformation (JR/fget this :searchRequest) @l_product)))
(JR/signature 'InventorySearch :jm_getProduct_1 "Ljava/lang/String;" 'jm_getProduct_1)



