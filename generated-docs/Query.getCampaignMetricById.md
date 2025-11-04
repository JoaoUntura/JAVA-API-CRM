# Query.getCampaignMetricById: CampaignMetric
                 
## Arguments
| Name | Description | Required | Type |
| :--- | :---------- | :------: | :--: |
| id |  | ✅ | ID! |
            
## Example
```graphql
{
  getCampaignMetricById(id: "random12345") {
    id
    campaign
    date
    impressions
    clicks
    acquisitions
    budget
    spend
    additional_expenses
    gross_revenue
    taxes
    fees
    leads
    netSales
    profit
    profitMargin
    roas
    roi
    cpc
    cpl
    cpa
    cpm
    ctr
    createdAt
  }
}

```