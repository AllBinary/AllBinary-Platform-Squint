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
;; package views.admin.inventory.listings

(ns ProductListing (:require-macros [JR]))

(JR/register 'ProductListing nil '[ProductListingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :directory nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :storeFronts nil)
  (JR/fdefault this :staticPages nil)
  (JR/fdefault this :inventory nil)
  (JR/fdefault this :searchRequest nil)
  (JR/fdefault this :INVENTORY nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
    (JR/fset this :INVENTORY ".InventoryView")
  this)

    
(defn jinit_1 [this p_searchRequest]
  (let [ l_searchRequest (volatile! p_searchRequest)]
    nil (jinitfields this)
        (JR/fset this :searchRequest @l_searchRequest)
        (JR/fset this :storeFronts (StoreFrontsEntity/jnew_0))
        (JR/fset this :staticPages (StaticPagesEntity/jnew_0))
        (JR/fset this :inventory (InventoryEntity/jnew_0)))
  this)

(defn jnew_1 [p_searchRequest ]
  (let [o (JR/alloc 'ProductListing)] (jinit_1 o p_searchRequest) o))

    
(defn jm_getHashSet_1 [this p_storeFront]
  (let [ l_storeFront (volatile! p_storeFront) l_inventoryColumnUtil (volatile! nil) l_keywords (volatile! nil) l_subStoreVector (volatile! nil) l_size (volatile! nil) l_subStore (volatile! nil) l_substoreKeywords (volatile! nil) l_index (volatile! nil) l_uniqueTokens (volatile! nil) l_keywordHashSet (volatile! nil)]
        (vreset! l_inventoryColumnUtil (JR/scall 'InventoryColumnUtil :jm_getInstance_0))
        (vreset! l_keywords (JR/invoke @l_inventoryColumnUtil :jm_getColumnWhereLike_3 (JR/fget this :inventory) (JR/invoke @l_storeFront :jm_getCategoryPath_0) (JR/fget (JR/fget this :basicItemData) :KEYWORDS)))
        (vreset! l_subStoreVector (JR/invoke @l_storeFront :jm_getSubStores_0))
        (vreset! l_size (JR/invoke @l_subStoreVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_subStore (JR/invoke @l_subStoreVector :jm_get_1 @l_index))
            (vreset! l_substoreKeywords (JR/invoke @l_inventoryColumnUtil :jm_getColumnWhereLike_3 (JR/fget this :inventory) (str (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR)) (JR/s @l_subStore)) (JR/fget (JR/fget this :basicItemData) :CATEGORY)))
            (JR/invoke @l_keywords :jm_addAllList_1 @l_substoreKeywords)))
        (vreset! l_uniqueTokens (UniqueTokens/jnew_0))
        (vreset! l_keywordHashSet (JR/invoke @l_uniqueTokens :jm_getWhithoutDashesAndSkipNumberOnlyTokens_1 @l_keywords))
        @l_keywordHashSet))
(JR/signature 'ProductListing :jm_getHashSet_1 "Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_getHashSet_1)

    
(defn jm_savePage_2 [this p_file p_data]
  (let [ l_file (volatile! p_file) l_data (volatile! p_data) l_newFile (volatile! nil) l_idOutData (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :STATICPAGEGENERATIONLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Creating File: ") (JR/s @l_file)) this "generateAll()")))
        (vreset! l_newFile (JR/scall 'AbFile :jm_createAbFile_1 @l_file))
        (if (JR/invoke @l_newFile :jm_exists_0)
            (do
            (JR/invoke @l_newFile :jm_delete_0)))
        (JR/invoke @l_newFile :jm_createNewFile_0)
        (if (JR/invoke @l_newFile :jm_exists_0)
            (do
            (vreset! l_idOutData (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_newFile))
            (JR/invoke @l_idOutData :jm_writeBytes_1 @l_data)
            (JR/invoke @l_idOutData :jm_flush_0)
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_idOutData)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :STATICPAGEGENERATIONLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Wrote Total Bytes: ") (JR/s (JR/invoke @l_newFile :jm_length_0))) this "generateAll()"))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Could Not Create: ") (JR/s @l_file))))))))
(JR/signature 'ProductListing :jm_savePage_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_savePage_2)

    
(defn jm_create_4 [this p_keywordData p_keywordFilenameHashMap p_vector p_staticPath]
  (let [ l_keywordData (volatile! p_keywordData) l_keywordFilenameHashMap (volatile! p_keywordFilenameHashMap) l_vector (volatile! p_vector) l_staticPath (volatile! p_staticPath) l_stringBuffer (volatile! nil) l_hashMap (volatile! nil) l_pageName (volatile! nil) l_searchParams (volatile! nil) l_abeClientInformation (volatile! nil) l_inventorySearchUtil (volatile! nil) l_productListingPages (volatile! nil) l_indexStr (volatile! nil) l_file (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_hashMap (JR/scall 'SpecialCharacterUtil :jm_getHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (vreset! l_pageName (JR/invoke (Replace/jnew_1 @l_hashMap) :jm_all_1 @l_keywordData))
        (vreset! l_searchParams (JR/invoke (JR/fget this :searchRequest) :jm_getParams_0))
        (JR/invoke @l_searchParams :jm_add_2 (JR/fget (JR/fget this :basicItemData) :KEYWORDS) @l_keywordData)
        (JR/invoke @l_searchParams :jm_setStartPage_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :searchRequest) :jm_setParams_1 @l_searchParams)
        (JR/invoke (JR/fget this :searchRequest) :jm_setFileBaseName_1 @l_pageName)
        (vreset! l_abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
        (vreset! l_inventorySearchUtil (JR/scall 'InventorySearchUtil :jm_getInstance_0))
        (vreset! l_productListingPages (JR/invoke @l_inventorySearchUtil :jm_search_3 @l_abeClientInformation (JR/fget this :searchRequest) @l_vector))
        (do (vreset! l_index 0)
            (JR/jfor true false (< @l_index (JR/alen @l_productListingPages)) (do (JR/vinc l_index 1 :int false))
            (if (nil? (JR/aget* @l_productListingPages @l_index))
                (do
                (JR/jbreak)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :STATICPAGEGENERATIONLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Saving Listing: ") (JR/s @l_index)) this "generateAll()")))
            (vreset! l_indexStr (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (if (> @l_index 0)
                (do
                (vreset! l_indexStr (JR/to-string-of (long @l_index)))))
            (JR/invoke @l_keywordFilenameHashMap :jm_put_2 @l_keywordData (str (JR/s @l_pageName) (JR/s @l_indexStr)))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_staticPath))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_pageName)
            (JR/invoke @l_stringBuffer :jm_append_1 @l_indexStr)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :DEFAULT))
            (vreset! l_file (JR/to-string-of @l_stringBuffer))
            (if (not (JR/invoke (JR/fget this :directory) :jm_create_1 @l_staticPath))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Could Not Create Directory: ") (JR/s @l_staticPath))))))
            (JR/invoke this :jm_savePage_2 @l_file (JR/aget* @l_productListingPages @l_index))))))
(JR/signature 'ProductListing :jm_create_4 "Ljava/lang/String;Ljava/util/HashMap;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/logic/io/path/AbPath;" 'jm_create_4)

    
(defn jm_addStaticPageInfoToDatabase_2 [this p_storeFront p_keywordFilenameHashMap]
  (let [ l_storeFront (volatile! p_storeFront) l_keywordFilenameHashMap (volatile! p_keywordFilenameHashMap) l_keywordHashSet (volatile! nil) l_keywordArray (volatile! nil) l_size (volatile! nil) l_insertVector (volatile! nil) l_keywordData (volatile! nil) l_fileName (volatile! nil) l_index (volatile! nil)]
        (vreset! l_keywordHashSet (JR/invoke @l_keywordFilenameHashMap :jm_keySet_0))
        (vreset! l_keywordArray (JR/invoke @l_keywordHashSet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_keywordArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_insertVector (BasicArrayListD/jnew_0))
            (vreset! l_keywordData (JR/aget* @l_keywordArray @l_index))
            (vreset! l_fileName (JR/invoke @l_keywordFilenameHashMap :jm_get_1 @l_keywordData))
            (JR/invoke @l_insertVector :jm_add_1 (JR/invoke @l_storeFront :jm_getName_0))
            (JR/invoke @l_insertVector :jm_add_1 @l_keywordData)
            (JR/invoke @l_insertVector :jm_add_1 @l_fileName)
            (JR/invoke (JR/fget this :staticPages) :jm_insert_1 @l_insertVector)))))
(JR/signature 'ProductListing :jm_addStaticPageInfoToDatabase_2 "Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;Ljava/util/HashMap;" 'jm_addStaticPageInfoToDatabase_2)

    
(defn jm_generateAll_0 [this]
  (let [ l_storeFront (volatile! nil) l_stringBuffer (volatile! nil) l_staticPath (volatile! nil) l_keywordHashSet (volatile! nil) l_keywordArray (volatile! nil) l_size (volatile! nil) l_keywordFilenameHashMap (volatile! nil) l_inventorySearchUtil (volatile! nil) l_vector (volatile! nil) l_keywordData (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_storeFront (JR/invoke (JR/fget this :searchRequest) :jm_getStoreFront_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFront :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFront :jm_getStaticPath_0))
            (vreset! l_staticPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :STATICPAGEGENERATIONLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Store Static Pages Path: ") (JR/s @l_staticPath)) this "generateAll()")))
            (vreset! l_keywordHashSet (JR/invoke this :jm_getHashSet_1 @l_storeFront))
            (vreset! l_keywordArray (JR/invoke @l_keywordHashSet :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keywordArray))
            (vreset! l_keywordFilenameHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (if (== @l_size 0)
                (do
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Products For ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFront :jm_getName_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " Store Not Found")
                (JR/jreturn (JR/to-string-of @l_stringBuffer))))
            (vreset! l_inventorySearchUtil (JR/scall 'InventorySearchUtil :jm_getInstance_0))
            (vreset! l_vector (JR/invoke @l_inventorySearchUtil :jm_getBasicItemIdColumn_1 (JR/fget this :searchRequest)))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_keywordData (JR/aget* @l_keywordArray @l_index))
                (if (> (JR/slength @l_keywordData) 1)
                    (do
                    (JR/invoke this :jm_create_4 @l_keywordData @l_keywordFilenameHashMap @l_vector @l_staticPath)))))
            (JR/invoke this :jm_addStaticPageInfoToDatabase_2 @l_storeFront @l_keywordFilenameHashMap)
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Static Files Generated Successfully For ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFront :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " it used packages ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFront :jm_getPackageLocation_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :INVENTORY))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_generateAll_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName) l_stringBuffer (volatile! nil) l_storeFrontVector (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (some? @l_storeName)
                (do
                (if (not (== (JR/invoke @l_storeName :jm_compareTo_1 (JR/sget 'GLOBALS2 "GENERATEALLSTORES")) 0))
                    (do
                    (JR/invoke (JR/fget this :searchRequest) :jm_setStoreFront_1 (JR/invoke (JR/fget this :storeFronts) :jm_getStoreFrontInterface_1 @l_storeName))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_generateAll_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "<br />"))
                    (do
                    (vreset! l_storeFrontVector (JR/invoke (JR/fget this :storeFronts) :jm_getStoreFrontNames_0))
                    (vreset! l_size (JR/invoke @l_storeFrontVector :jm_size_0))
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_storeName (JR/invoke @l_storeFrontVector :jm_get_1 @l_index))
                        (JR/invoke (JR/fget this :searchRequest) :jm_setStoreFront_1 (JR/invoke (JR/fget this :storeFronts) :jm_getStoreFrontInterface_1 @l_storeName))
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_generateAll_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "<br />"))))))
                (do
                (JR/jreturn "Generation Failed No Store Specified<br/>")))
            (JR/invoke @l_stringBuffer :jm_append_1 "All Static Pages Generated<br/>")
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'ProductListing :jm_generateAll_1 "Ljava/lang/String;" 'jm_generateAll_1)



