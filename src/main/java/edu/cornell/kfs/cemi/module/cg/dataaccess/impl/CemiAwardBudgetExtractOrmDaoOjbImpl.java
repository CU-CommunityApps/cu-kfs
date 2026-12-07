package edu.cornell.kfs.cemi.module.cg.dataaccess.impl;

import java.util.stream.Stream;

import org.apache.ojb.broker.query.Criteria;
import org.apache.ojb.broker.query.QueryByCriteria;

import edu.cornell.kfs.cemi.module.cg.batch.businessobject.CemiAwardBudgetExtractAwardDataBo;
import edu.cornell.kfs.cemi.module.cg.dataaccess.CemiAwardBudgetExtractOrmDao;
import edu.cornell.kfs.cemi.sys.dataaccess.impl.CemiOrmDaoOjbImplBase;
import edu.cornell.kfs.sys.util.CuOjbUtils;

public class CemiAwardBudgetExtractOrmDaoOjbImpl extends CemiOrmDaoOjbImplBase implements CemiAwardBudgetExtractOrmDao {

    private static final String AWARD_ID_PROPERTY_NAME = "awardId";

    @Override
    public Stream<CemiAwardBudgetExtractAwardDataBo> getAwardExtractDataForCemiAwardBudgetExtractAsCloseableStream() {
        final Criteria criteria = new Criteria();

        final QueryByCriteria query = new QueryByCriteria(CemiAwardBudgetExtractAwardDataBo.class, criteria);
        query.addOrderByAscending(AWARD_ID_PROPERTY_NAME);

        return CuOjbUtils.buildCloseableStreamForQueryResults(
                CemiAwardBudgetExtractAwardDataBo.class,
                () -> getPersistenceBrokerTemplate().getIteratorByQuery(query));
    }

}
